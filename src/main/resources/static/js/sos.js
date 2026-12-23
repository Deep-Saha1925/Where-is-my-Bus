/* Passenger SOS on the tracking page. Uses rideId, busLocation and lastLocTs from track.js. */
(function () {
  "use strict";
  var NUMBER = "112"; // India's emergency number (139 is Railways only)
  var mine = null;
  var bn = window.I18N && I18N.lang() === "bn";
  function t(en, b) { return bn ? b : en; }
  function el(tag, css, text) {
    var e = document.createElement(tag);
    e.style.cssText = css || "";
    if (text) e.textContent = text;
    return e;
  }
  var BTN = "display:block;box-sizing:border-box;width:100%;margin-top:8px;padding:13px;border:0;border-radius:12px;" +
      "font:700 15px inherit;font-family:inherit;text-align:center;text-decoration:none;cursor:pointer;color:#fff;background:";
  function link(text, color, href) { var a = el("a", BTN + color, text); a.href = href; return a; }
  function button(text, color, fn) { var b = el("button", BTN + color, text); b.type = "button"; b.onclick = fn; return b; }
  function map(p) { return "https://maps.google.com/?q=" + p.latitude + "," + p.longitude; }
  function busNo() { return document.getElementById("busNumberDisplay").textContent.trim(); }
  function message() {
    var m = "EMERGENCY. I need police help. Bus " + busNo() + ".";
    if (busLocation) m += " Bus location " + map(busLocation) + " at " + new Date(lastLocTs).toLocaleTimeString() + ".";
    if (mine) m += " My location " + map(mine) + ".";
    return m;
  }

  var fab = el("button", "position:fixed;right:14px;bottom:calc(var(--sheet-h,110px) + 14px);z-index:45;width:62px;height:62px;" +
      "border-radius:50%;border:3px solid #fff;background:#d92d20;color:#fff;font-weight:800;font-size:17px;cursor:pointer;", "SOS");
  fab.type = "button";
  document.body.appendChild(fab);

  var back = el("div", "position:fixed;inset:0;z-index:70;background:rgba(0,0,0,.65);display:none;overflow-y:auto;");
  var box = el("div", "max-width:420px;margin:24px auto;background:#fff;color:#111;border-radius:16px;padding:16px;");
  back.appendChild(box);
  document.body.appendChild(back);

  var sms, info, stations, status;
  function refresh() {
    sms.href = "sms:" + NUMBER + "?body=" + encodeURIComponent(message());
    info.textContent = "Bus " + busNo() + (busLocation
        ? " · " + busLocation.latitude.toFixed(5) + ", " + busLocation.longitude.toFixed(5) + " · " + new Date(lastLocTs).toLocaleTimeString()
        : " · " + t("location not available", "অবস্থান পাওয়া যায়নি"));
  }

  async function findPolice() {
    var p = mine || busLocation;
    if (!p) return;
    stations.textContent = t("Finding police stations nearby…", "কাছের থানা খোঁজা হচ্ছে…");
    var q = '[out:json][timeout:10];nwr["amenity"="police"](around:10000,' + p.latitude + "," + p.longitude + ");out center 30;";
    var list = [];
    try {
      var res = await fetch("https://overpass-api.de/api/interpreter?data=" + encodeURIComponent(q));
      list = (await res.json()).elements.map(function (e) {
        var c = e.center || e, tg = e.tags || {};
        return { name: tg.name || "Police station", phone: tg.phone || tg["contact:phone"], latitude: c.lat, longitude: c.lon,
                 km: Geo.distanceM(p.latitude, p.longitude, c.lat, c.lon) / 1000 };
      }).sort(function (a, b) { return a.km - b.km; }).slice(0, 3);
    } catch (_) {}
    stations.textContent = "";
    list.forEach(function (s) {
      var row = el("div", "padding:8px 0;border-top:1px solid #ddd;font-size:14px;", s.name + " · " + s.km.toFixed(1) + " km  ");
      var dir = el("a", "color:#1d4ed8;margin-right:12px;", t("Map", "ম্যাপ"));
      dir.href = map(s); dir.target = "_blank"; dir.rel = "noopener";
      row.appendChild(dir);
      if (s.phone) {
        var call = el("a", "color:#1d4ed8;", t("Call", "কল"));
        call.href = "tel:" + s.phone.split(";")[0].replace(/[^+\d]/g, "");
        row.appendChild(call);
      }
      stations.appendChild(row);
    });
    var all = el("a", "display:block;color:#1d4ed8;padding:8px 0;font-size:14px;", t("Search police stations in Google Maps", "গুগল ম্যাপে থানা খুঁজুন"));
    all.href = "https://www.google.com/maps/search/police+station/@" + p.latitude + "," + p.longitude + ",14z";
    all.target = "_blank"; all.rel = "noopener";
    stations.appendChild(all);
  }

  async function alertControl() {
    if (!confirm(t("Send an SOS alert for this bus? Use only in a real emergency.", "এই বাসের জন্য SOS পাঠাবেন? শুধু জরুরি অবস্থায় ব্যবহার করুন।"))) return;
    status.textContent = t("Sending…", "পাঠানো হচ্ছে…");
    try {
      var res = await fetch("/api/passenger/sos", {
        method: "POST", headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ rideId: Number(rideId), latitude: mine && mine.latitude, longitude: mine && mine.longitude })
      });
      var data = await res.json().catch(function () { return {}; });
      status.textContent = res.ok
          ? t("Alert recorded for the control room. Police are NOT informed by this: call " + NUMBER + ".",
              "কন্ট্রোল রুমের জন্য সতর্কতা জমা হয়েছে। এতে পুলিশ জানতে পারে না: " + NUMBER + " নম্বরে কল করুন।")
          : (data.error || "Failed. Call " + NUMBER + ".");
    } catch (_) {
      status.textContent = t("No connection. Call " + NUMBER + ".", "সংযোগ নেই। " + NUMBER + " নম্বরে কল করুন।");
    }
  }

  fab.onclick = function () {
    box.textContent = "";
    info = el("div", "font-size:13px;margin-bottom:4px;");
    sms = link(t("Send SMS with bus location", "বাসের অবস্থান SMS করুন"), "#b45309", "#");
    status = el("div", "font-size:13px;font-weight:700;margin-top:8px;");
    stations = el("div", "margin-top:8px;");
    box.append(el("h3", "margin:0 0 6px;", t("Emergency SOS", "জরুরি SOS")), info,
        link(t("Call ", "কল করুন ") + NUMBER, "#d92d20", "tel:" + NUMBER), sms,
        button(t("Share on WhatsApp", "WhatsApp-এ পাঠান"), "#15803d", function () {
          window.open("https://wa.me/?text=" + encodeURIComponent(message()), "_blank", "noopener");
        }),
        button(t("Alert bus control room", "বাস কন্ট্রোল রুমকে জানান"), "#1f2937", alertControl),
        status, stations,
        button(t("Close", "বন্ধ করুন"), "#6b7280", function () { back.style.display = "none"; }));
    back.style.display = "block";
    refresh();
    findPolice();
    if (navigator.geolocation) navigator.geolocation.getCurrentPosition(function (pos) {
      mine = { latitude: pos.coords.latitude, longitude: pos.coords.longitude };
      refresh();
      findPolice();
    }, function () {}, { enableHighAccuracy: true, timeout: 10000 });
  };
})();
