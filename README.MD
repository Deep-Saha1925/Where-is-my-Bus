<div align="center">

<img src="images/logo.png" width="120" alt="WIMB Logo"/>

<h1>Where Is My Bus</h1>
<h3>Real-time bus tracking for North Bengal</h3>


[![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=java)](https://www.java.com)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.x-brightgreen?style=flat-square&logo=springboot)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Neon-4169E1?style=flat-square&logo=postgresql)](https://neon.tech)
[![Redis](https://img.shields.io/badge/Redis-Upstash-red?style=flat-square&logo=redis)](https://upstash.com)
[![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.x-005F0F?style=flat-square&logo=thymeleaf)](https://www.thymeleaf.org)
[![Tailwind CSS](https://img.shields.io/badge/Tailwind-CSS-38bdf8?style=flat-square&logo=tailwindcss)](https://tailwindcss.com)
[![Docker](https://img.shields.io/badge/Docker-Deployed-2496ED?style=flat-square&logo=docker)](Dockerfile)
[![Render](https://img.shields.io/badge/Hosted%20on-Render-46E3B7?style=flat-square&logo=render)](https://render.com)
[![License](https://img.shields.io/badge/License-Proprietary%20(All%20Rights%20Reserved)-red?style=flat-square)](LICENSE)

*Solving the problem of uncertain bus timings in semi-urban and rural regions*

**🔗 Live: [where-is-my-bus-8z4a.onrender.com](https://where-is-my-bus-8z4a.onrender.com)**
*(Free-tier hosting — the app sleeps after 15 minutes idle, so the first request after a gap may take 30–50s to wake up.)*

[Features](#-features) · [Tech Stack](#-tech-stack) · [Screenshots](#-screenshots) · [Live Updates](#-live-updates-websocket) · [Tracking Page](#-the-tracking-page) · [Bus Number Search](#-search-by-bus-number) · [Tap-Anywhere Cards](#-tap-anywhere-on-a-bus-card) · [Splash Screen](#-splash-screen) · [Upcoming Buses](#-upcoming-scheduled-buses) · [Testing Without a Bus](#-testing-without-a-bus-simulate-location) · [Login Rate Limiting](#-login-rate-limiting--cors) · [Ghost Rides](#-ghost-rides-auto-end) · [Automated Tests](#-automated-tests) · [Driver App](#-driver-app-background-gps) · [Location Clean-up](#-location-history-clean-up) · [Redis Outages](#-when-redis-is-down) · [Use My Location](#-use-my-location-passenger) · [Notices & Driver Reports](#-notices--driver-reports) · [Setup](#-setup--run) · [Deployment](#-deployment) · [API Docs](#-api-endpoints) · [License](#-license) · [Author](#-author) · [Depot Dashboard](#-depot-dashboard) · [Return Routes](#-return-routes) · [Route Finder](#-route-finder)

</div>

---

## 📖 About

**Where Is My Bus (WIMB)** is a real-time, route-based bus tracking system built for North Bengal. Unlike traditional systems, WIMB uses a **hybrid approach** combining live GPS data with Excel-driven route and access-control files — making it practical, offline-friendly, and maintainable by non-technical staff, without needing anyone to touch code.

> No app install needed. Works in any browser. Designed for low-connectivity areas.

---

## ✨ Features

<table>
<tr>
<td width="50%">

### 🧑‍💼 For Passengers
- 🔍 Search buses by source & destination
- 📍 **Use my location**: a crosshair button in the From field fills in the nearest stop; the tracking page shows how far the bus is from you and can send your location to a friend (WhatsApp, SMS...), see [Use My Location](#-use-my-location-passenger)
- <img src="src/main/resources/static/images/logo.png" width="18" alt="bus"> **Search by bus number** — a third tab next to Live Buses and Depot Routes; type `wb23a1245` and find `WB-23A-1245` (case, spaces and dashes ignored, partial numbers work), see [Search by Bus Number](#-search-by-bus-number)
- 🕒 **Upcoming scheduled buses** — if no bus is running right now (say it is 10:55 and the next bus leaves at 11:00), the search no longer ends at *"not available"*: it lists the next buses from the timetable (*Due in 5 min*, *In 25 min*) and any that are **late / not live yet**, see [Upcoming Scheduled Buses](#-upcoming-scheduled-buses)
- ⚠️ **Report a problem** — wrong bus location, bus not running, staff behaviour, app problem: from the tracking page (⋮ menu or ⚠️ Report chip) or the home page footer, no login needed, see [Notices & Driver Reports](#-notices--driver-reports)
- 📱 **Phone-friendly pages** — safe-area padding on notched phones, pinch-zoom allowed, 44px tap targets, a header that fits 320px screens, and toasts that sit above the bottom sheet
- ⌨️ Custom styled autocomplete dropdown for stop search — type-ahead matching with highlighted results, arrow-key navigation, and click-to-select (no plain browser popup)
- 🕐 Recent searches with quick results
- ✨ **Splash screen only when you open the app** — not every time you come back from the tracking page. Returning visits show the home page instantly, see [Splash Screen](#-splash-screen)
- 👆 **Tap anywhere on a bus card** to open its tracker — not just the small **Track Bus** button. Works on the route search and the Bus Number tab; the cards show a pointer, an indigo border and a brighter button on hover, see [Tap Anywhere on a Bus Card](#-tap-anywhere-on-a-bus-card)
- 📍 Live route timeline in the style of a train tracker — **arrival time on the left, departure time on the right** of every stop, a thick rail with the bus on it, and it opens with the bus scrolled to the middle of the screen, then you scroll freely, see [The Tracking Page](#-the-tracking-page)
- 🕒 **Arrival and departure for every stop** — upcoming stops show an estimate (*"in 12 min"*), stops the bus has passed keep the time it actually arrived and the time it left (and how long it halted)
- ⏱️ **ETA per stop** from the bus's *real recent speed* plus each stop's scheduled halt, with a summary of when the bus reaches **your stop** and the **destination**
- 🔄 **Reload button** on the tracking page; automatic refreshes read from a short-lived cache to spare the server, the button always fetches fresh data
- ⏰ **Alarm** — get alerted when the bus is about 5 minutes from your stop (page must stay open)
- 📊 Bottom status sheet — *"Running · next X"* / *"Arrived Y"*, progress bar, **Next stop** and **Crossed** cells, GPS-signal status
- 🌙 Dark mode by default, light mode from the ⋮ menu (your choice is remembered)
- 🧭 One-tap header shortcuts to the Driver panel and Admin login — no manual URL typing needed
- 📢 **Notice banner** at the top of the home page for route or bus problems posted by the admin (diversion, breakdown, strike...), colour-coded by severity, see [Notices & Driver Reports](#-notices--driver-reports)

</td>
<td width="50%">

### 🚗 For Drivers
- 🏢 Log in with your **bus number + depot + depot code** (no personal account needed) — asked every time the page is opened
- ↩️ A bus runs one route, so if that bus already has a running ride the app **goes straight back into it** (no "resume or start new" page) — the live ride screen with its **Stop Ride** button
- ⏳ A neutral **Loading…** screen shows while depots/routes load, so the page never flashes the wrong step
- 🛣️ Pick your Route first — Start Location / Destination are then scoped to just that route's stops, not a global list
- ⌨️ **Type to find your route**: the Route field is a search box, so a driver can type part of a name (`sil`) instead of only scrolling; tapping it still shows the full list
- ⚠️ **Report an issue** button (once logged in): breakdown, road blockage / diversion, new route or stop request, or anything else, sent straight to the admin, with the report's status **and the admin's reply** shown back in the app (a red count on the button flags unread replies), see [Notices & Driver Reports](#-notices--driver-reports)
- 🗺️ GPS coordinates from Excel (no GPS needed at start)
- 📍 **Current stop position** card on the ride screen — "At KOLKATA" / "Between A → B (40%)", stop *n* of *N*, progress bar, and a Live/Simulated badge
- 🧪 **Simulate location** tab for testing without driving — it always follows the direction **the driver chose** (A → B), even when the route's Excel sheet lists the stops the other way round (B → A), see [Testing Without a Bus](#-testing-without-a-bus-simulate-location)
- 📡 Live location sent on every GPS tick (never dropped — see below), protected by a per-bus driver token, pushed to passengers instantly over WebSocket

</td>
</tr>
<tr>
<td width="50%">

### 🛡️ For Admins
- 🔐 Secure login (Spring Security)
- 📊 Live card grid of all active buses
- 🔎 Search by bus number, source or destination
- 📡 Live updates pushed via WebSocket the instant a ride starts, ends, or moves — 30s fallback poll only if the socket ever drops
- 🏢 **Depot Codes tab** — upload an Excel file to add/update every depot's driver code, no restart needed
- 🛣️ **Routes tab** — add new routes via Excel upload, rename a route and/or replace its stops, or delete one entirely — all without a restart. Each new route can also create its **return route** (B → A) automatically, with the Excel sheet reversed for you, see [Return Routes](#-return-routes)
- 🔎 **Route Finder tab** — type *From* and *To*, see every route between them (direct, passing through both, or running the other way), open one and **update its details and stops** (add / insert / move / remove a stop, with a live sketch of the route), see [Route Finder](#-route-finder)
- 📄 Built-in "download example template" for both depot codes and routes, so the file format is never a guessing game
- 📢 **Notices tab** — publish, hide or delete passenger notices, with severity, optional route / bus tag and auto-expiry
- 📥 **Reports tab** — an inbox of **driver, passenger and depot** reports and requests (each tagged <img src="src/main/resources/static/images/logo.png" width="18" alt="bus"> Driver / 🧍 Passenger / 🏢 Depot, passenger contact shown) with a status workflow (New → Under review → Need info → Approved / Rejected), internal notes, **a reply the driver or depot reads on their own screen**, a "new" counter on the tab, and one-step **Publish as notice**

</td>
<td width="50%">

### ⚙️ System Highlights
- 📊 Excel = single source of truth for routes **and** depot codes
- 🛣️ Multiple independent routes can coexist — each with its own stop list, own name, own code
- 🔁 Auto forward & reverse direction detection
- ❌ No false bus visibility after source stop
- 🗂️ JSON auto-synced from Excel on startup
- 🔐 Admin auth via config file, no DB needed
- 🔑 Driver actions protected by a short-lived, per-bus token — not just an open endpoint
- 👻 **Ghost buses are handled automatically**: a ride whose driver goes silent is hidden from passengers after 5 minutes and ended after 30, see [Ghost Rides](#-ghost-rides-auto-end)
- 🛡️ Driver login is **brute-force protected** (failed attempts counted per IP, per depot and per bus, then locked out with HTTP 429), see [Login Rate Limiting & CORS](#-login-rate-limiting--cors)
- ⚡ Redis buffer for high-frequency GPS writes
- 🧠 In-memory active-ride cache — driver token checks on the GPS hot path no longer hit Postgres at all (see [Active Ride Cache](#-active-ride-cache))
- 📡 WebSocket push for live tracking — replaces the old 3s/5s polling, see [Live Updates](#-live-updates-websocket)
- 🔎 Bus-number search runs as a **database query** (not "load every ride, filter in the browser") with a short server cache and a per-tab cache, see [Search by Bus Number](#-search-by-bus-number)
- 🔄 Auto batch flush Redis → PostgreSQL every 60s
- 🐳 Containerized with Docker, deployed on Render
- 🗺️ Route file paths normalized at load time — Excel files registered on one OS (e.g. Windows during local dev) still resolve correctly in production on Linux

</td>
</tr>
<tr>
<td width="50%">

### 🏢 For Depot Staff
- 🔐 Own sign-in: pick the depot, enter its **depot code** (the same code the drivers use), land on `/depot/dashboard`, see [Depot Dashboard](#-depot-dashboard)
- <img src="src/main/resources/static/images/logo.png" width="18" alt="bus"> **Buses tab** — every bus of the depot as a live card (*Running* / *Not reporting* / *Idle*), summary counts, search and status filters, refreshed every 10 seconds
- 👆 **Tap a bus** — side panel with its route, when the trip started, last GPS update, a **live map** with the bus on it, and its last 10 trips
- 📝 **Request / report to the admin** — add a route, fix a route, add a stop, bus problem, other; the admin's status **and reply** come back on the same screen (a red count flags unread replies)
- 🗺️ **Routes tab** — add, edit (details, buses, departure times, stops file) and delete the depot's **own** routes without waiting for the admin, with an automatic return route
- 🔎 **Find route tab** — look up any route between two places and update the ones the depot is allowed to change
- 🌗 Dark / light theme, phone-friendly side panels

</td>
<td width="50%">

### 🛣️ Route Management Highlights
- 🔁 **Return routes**: upload A → B and B → A is created with it — stops reversed, stop numbers renumbered, distances recalculated, same buses copied, see [Return Routes](#-return-routes)
- 🔎 **Route Finder** for admin **and** depot: search by *From → To*, edit stops in a table, spread distances by coordinates, optionally update the return route in the same save
- 🧱 **Ownership rules**: a depot can edit routes it added or that start at it, delete only its own; the admin can do everything
- ✅ **Checked before it goes live**: every uploaded or edited stop list is validated (2–300 stops, names, real coordinates, distances never going backwards) and the old route stays untouched if it fails
- 🚦 **Safe while buses run**: stops can't be replaced and a route can't be deleted while a bus is running on it
- 🧾 **Audit trail**: every depot route change appears in the admin's Reports tab as an already-approved entry
- <img src="src/main/resources/static/images/logo.png" width="18" alt="bus"> **One logo everywhere**: the project logo replaces the old bus emoji across the passenger site, driver page, admin and depot screens

</td>
</tr>
</table>

---

## 🛠️ Tech Stack

### Backend
| Technology | Version | Purpose |
|---|---|---|
| Java | 21 | Core language |
| Spring Boot | 4.x | REST API framework |
| Spring Security | 6.x | Admin authentication |
| Spring WebSocket (STOMP) | — | Live push for GPS locations & active-ride list — see [Live Updates](#-live-updates-websocket) |
| Thymeleaf | 3.x | Server-rendered views for `driver.html`, `admin.html`, `admin-buses.html`, `depot-dashboard.html` |
| Apache POI | 5.x | Excel processing (routes **and** depot codes, via `WorkbookFactory` — accepts `.xlsx`, `.xls`, `.xlsm`) |
| PostgreSQL (Neon, hosted) | 16+ | Persistent ride, location & route storage |
| Redis (Upstash, hosted) | — | High-frequency GPS location buffer + driver token store |
| Jackson | 2.x | JSON sync for stop dropdowns |
| Docker | — | Multi-stage build (Maven build → slim JRE runtime image) |

> ⚠️ Both the database and Redis connection strings are supplied via **environment variables** (`DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `REDIS_HOST`, `REDIS_PORT`, `REDIS_PASSWORD`) — never hardcoded in `application.properties`, and never committed to the repo. See [Deployment](#-deployment) for the full list.

### Frontend
| Technology | Purpose |
|---|---|
| HTML5 | Page structure |
| Tailwind CSS | Layout utilities on the home, login and driver pages (the tracking page uses its own small stylesheet, no Tailwind) |
| Google Fonts (Oswald, Inter, JetBrains Mono) | Brand type system — Oswald for headers/labels, Inter for body text, JetBrains Mono for IDs/codes/data |
| Vanilla JavaScript | All interactivity, including a custom-built autocomplete dropdown (stop search) with keyboard navigation and match highlighting, and a reusable type-to-search picker (`searchable-select.js`) for the driver's route |
| SockJS + stomp.js | WebSocket client for live bus tracking (loaded via cdnjs), with a graceful fallback poll if the connection ever drops |
| Font Awesome | Icons (admin map view, header shortcuts, stop dropdown) |
| Leaflet.js + OpenStreetMap tiles | Live map view of all active buses, and the bus map in the depot dashboard (loaded from a CDN; the page falls back to a Google Maps link if it can't load) |

---

## 📸 Screenshots

<table>
<tr>
<td align="center" width="50%">
<img src="images/dashboard.png" width="100%"/>
<b>🏠 Passenger Search</b>
</td>
<td align="center" width="50%">
<img src="images/live-tracking.png" width="100%"/>
<b>🗺️ Live Route Timeline</b>
</td>
</tr>
<tr>
<td align="center" width="50%">
<img src="images/start-ride.png" width="100%"/>
<b>🚗 Driver Panel</b>
</td>
<td align="center" width="50%">
<img src="images/admin-panel.png" width="100%"/>
<b>🛡️ Admin Panel</b>
</td>
</tr>
</table>

---

## 🧱 Architecture
```
┌─────────────────────────────────────────────────────────┐
│                      DRIVER APP                         │
│    Depot + code verified once  →  X-Driver-Token issued │
│         Route picked  →  source/destination scoped to it │
│         GPS coordinates sent every tick, with token      │
└────────────────────────┬────────────────────────────────┘
                         │ POST /api/driver/verify (once)
                         │ GET  /api/routes/list, /api/routes/stops
                         │ POST /api/ride/start   (X-Driver-Token)
                         │ POST /api/ride/location (X-Driver-Token)
                         ▼
┌─────────────────────────────────────────────────────────┐
│              SPRING BOOT BACKEND                        │
│                                                         │
│   DriverAuthController ─► DriverAccessService (depot codes)│
│                        └─► DriverTokenService (Redis)    │
│   RideController  ──►  RideService  ──►  ActiveRideCache  │
│        └─ GET /api/ride/search ─► RideRepository (DB query) │
│                                   └─► BusSearchCache (5s)   │
│   LocationController ─► LocationService ──► ActiveRideCache│
│                        (in-memory rideId→busNumber, so    │
│                        every GPS ping's auth check is 0   │
│                        Postgres queries — see below)      │
│   RouteController ──►  RouteExcelLoader ─► Cache           │
│   AdminDepotController ─► DriverAccessService.reload()   │
│   AdminRouteController ─► RouteRepository + RouteExcelLoader│
│        └─ new route ─► ReverseRouteService (return route B→A)│
│   AdminRouteFinderController  ─┐                          │
│   DepotRouteFinderController  ─┴► RouteFinderService       │
│   DepotController (buses + bus detail) ─► DepotService,    │
│        DepotBusDetailService                                │
│   DepotReportController (requests to admin)                 │
│   DepotRouteController (depot's own routes) ─► RouteAccess  │
│                              │                          │
│                              ▼                          │
│                     RedisLocationService                 │
│                        │         │                      │
│               Write fast│         │Read latest          │
│                        ▼         ▼                      │
│                    ┌────────────────┐                   │
│                    │     REDIS      │  ← GPS buffer     │
│                    │ location:ride: │  ← driver:token:  │
│                    └───────┬────────┘                   │
│                            │ Flush every 60s            │
│                            │ or on ride end             │
│                            ▼                            │
│                    ┌────────────────┐                   │
│                    │   POSTGRESQL   │  ← Ride, Location, │
│                    │                │    Route, Bus      │
│                    └────────────────┘                   │
│                                                          │
│   LocationService / RideService ──► SimpMessagingTemplate │
│                                       │                  │
│                                       ▼                  │
│                        ┌─────────────────────────┐       │
│                        │   WEBSOCKET (STOMP)    │       │
│                        │  /topic/ride/{rideId}   │       │
│                        │  /topic/activeRides     │       │
│                        └─────────────────────────┘       │
└────────────┬───────────────────────┬────────────────────┘
             │                       │ live push (WS)
             │ GET last-loc / active rides (fallback poll)
             ▼                       ▼
┌────────────────────┐   ┌───────────────────────────────┐
│   PASSENGER UI     │   │        EXCEL FILES            │
│                    │   │                               │
│  Route Timeline    │   │  Routes: stop_name, lat, lng,  │
│  ETA per stop      │   │  distance_km, slack_min        │
│  Live bus icon     │   │  Depot codes: depot_name, code │
└────────────────────┘   └───────────────────────────────┘

                    ADMIN ACCESS
                         │
                         ▼
              Spring Security Filter
                         │
              InMemoryUserDetailsManager
              (credentials from environment variables)
                         │
                         ▼
     /admin-buses.html (Active Buses / Depot Codes / Routes / Route Finder / Schedule / Notices / Reports tabs)

                    DEPOT ACCESS
                         │
                         ▼
              Same filter chain, role DEPOT
              (username "depot:NAME", password = that depot's code)
                         │
                         ▼
     /depot/dashboard  (Buses / Routes / Find route tabs + Request / report)
     /depot/api/**     (only the depot's own data; routes it may edit)
```

---

## ⚡ Redis Integration

WIMB uses Redis (hosted on Upstash) for two things: a **high-speed write buffer** for GPS location updates, and a lightweight **driver token store**.

### Why Redis for GPS?
GPS updates arrive every few seconds per active ride. Writing each update directly to the database causes high I/O and slow response times. Redis solves this by acting as an in-memory buffer.

### How it works

```
GPS Update (every ~3s)
        ↓
   Redis List (instant ~0.1ms write)
   key: location:ride:{rideId}
        ↓
   Scheduler (every 60s)  ──OR──  Ride ends (immediate flush)
        ↓
   PostgreSQL (batch saveAll)
```

### Performance Comparison

| Aspect | Without Redis | With Redis |
|---|---|---|
| Write speed | ~5–10ms (DB) | ~0.1ms (Redis) |
| DB load | Every 3s hit | Batched every 60s |
| Live tracking | Query DB each time | Read from Redis cache |
| Data safety | Always persisted | Flushed on ride end |

### Redis Key Structure
```
location:ride:1     →  List of JSON location objects
location:ride:2     →  List of JSON location objects
driver:token:<uuid> →  Bus number this token was issued for (TTL ~12h, one shift)
```

### Flush Strategy
- **Scheduled flush** — `LocationFlushScheduler` runs every 60 seconds, drains all Redis keys to the database
- **Ride end flush** — When a ride is cancelled or a new ride starts for the same bus, remaining Redis data is immediately flushed so no location data is ever lost
- **Token expiry** — driver tokens expire on their own after ~12 hours; no cleanup job needed

---

## 🧠 Active Ride Cache

Redis solves the GPS *write* problem — but until recently, every single location update still cost **two full Postgres queries** before that write ever happened: one to check the driver's token belongs to the ride's bus, one more (redundantly) inside the save logic itself. On a driver sending a GPS tick every few seconds, across even a handful of concurrently active buses, that's enough load to start queueing behind the connection pool — the exact bottleneck Redis was supposed to prevent, just one step earlier in the request.

`ActiveRideCache` closes that gap: a simple in-memory map of `rideId → busNumber` for every currently active ride, kept in sync when a ride starts, ends, or is cancelled, and rebuilt from the database on startup (so a restart doesn't strand an in-progress ride). Both `/api/location/update` and `/api/ride/location` now check this cache instead of querying Postgres — the driver-auth check on the hottest endpoint in the app now costs **zero** database queries.

```
GPS update arrives
        ↓
Check ActiveRideCache (in-memory, ~microseconds)
        ↓
Valid?  ──► write to Redis (see above) ──► push over WebSocket
Invalid? ──► reject, no DB touched either way
```

> ⚠️ **Single-instance limitation, by design (for now):** this cache lives in one JVM's memory, which is correct for the app's current single-Render-instance deployment but will *not* stay correct across multiple instances — a ride started on instance A wouldn't be visible to instance B's cache. When the app moves to a VPS running more than one instance, this needs to move to Redis (same pattern as `DriverTokenService` already uses), so every instance shares the same view of which rides are active. Noted directly in the code (`ActiveRideCache.java`) as well, so it isn't a surprise later.

---

## 📡 Live Updates (WebSocket)

Passenger and admin views used to **poll**: `track.html` hit `/api/location/last-loc/{rideId}` every 3 seconds per open tab, and `admin-buses.html` hit `/api/ride/active/all` every 5 seconds — load that scaled with how many people were *watching*, not with how many buses were actually moving. Ten passengers tracking the same bus meant ten requests every 3 seconds for data that usually hadn't changed at all.

That's now a **push**, over a STOMP-over-WebSocket connection (via SockJS, so it degrades gracefully on networks that block raw WebSocket):

```
Driver sends a GPS update
        ↓
LocationService.addLocation()
        ↓
   ┌────────────────────┬───────────────────────┐
   ▼                    ▼                       
Redis (buffer)   /topic/ride/{rideId}  ← track.js subscribes
                         
Ride starts / ends
        ↓
/topic/activeRides  ← admin-buses.js + track.js's auto-select both subscribe
```

| Topic | Who subscribes | Payload |
|---|---|---|
| `/topic/ride/{rideId}` | `track.html`, for the one bus a passenger is watching | `{ rideId, latitude, longitude, accuracy, timestamp }` — `timestamp` is an ISO-8601 instant ending in `Z` |
| `/topic/activeRides` | `admin-buses.html`'s bus grid; `track.html`'s auto-select-a-bus flow | The same list `/api/ride/active/all` returns |

- **Handshake endpoint:** `/ws` (public, same access level as the other passenger/driver-facing tracking endpoints)
- **Fallback polling kept as a safety net** — in case a socket silently dies (a flaky network, a proxy that kills idle connections):
  - `track.html` checks every **5s**, but *skips* the request while live pushes are arriving (anything newer than 15s). A healthy socket costs nothing extra; a broken one is noticed within seconds instead of the old 20s. Even when the socket is down, the check reads the page's short-lived cache first, so the server is asked at most about **once every 15 seconds** per open page (see [The Tracking Page](#-the-tracking-page)).
  - Switching back to the tab (phones put background tabs and their sockets to sleep) fetches the latest position immediately.
  - A dropped connection reconnects and re-subscribes automatically, keeping stomp.js's own disconnect handling intact.
  - `admin-buses.html` still falls back to a 30s poll.
- **Driver-side sends never drop the newest position.** `driver.js` posts at most once per 3s (once per 1s while simulating). A position arriving inside that window used to be discarded, so passengers only saw it at the next 10s heartbeat — or never, if the bus then stopped. It is now queued and sent as soon as the window ends, using whatever the *latest* position is by then.
- **Single-instance limitation:** the message broker (`registry.enableSimpleBroker`) is in-memory, same caveat as `ActiveRideCache` above — a message published on one instance won't reach a passenger connected to a different instance. Moving to multiple instances means swapping this for a real broker (e.g. Redis pub/sub relayed to STOMP, or RabbitMQ's STOMP plugin).

---

## <img src="src/main/resources/static/images/logo.png" width="28" alt="bus"> Search by Bus Number

Passengers can find a running bus directly by its number — the **Bus Number** tab on the home page (next to *Live Buses* and *Depot Routes*). Each result card shows the bus number, ride ID, source → destination and a Live badge, and **Track Bus** opens the normal tracking page for that ride (tapping anywhere on the card does the same). ETA is intentionally not shown on these cards: an ETA is measured to a passenger's boarding stop, and a bus-number search doesn't have one.

### How it works

```
Passenger types "wb23a"                 (400ms pause after the last key)
        ↓
Per-tab cache hit (15s)?  ── yes ──► show instantly, no request
        │ no
        ▼
GET /api/ride/search?busNumber=wb23a
        ↓
BusSearchCache hit (5s)?  ── yes ──► return cached list
        │ no
        ▼
RideRepository.searchByBusNumber(ACTIVE, "wb23a", top 20)   ← one SQL query, bus joined in
        ↓
exact matches first, then alphabetical → cached → returned
```

- **Matching** ignores case, spaces, dashes, underscores, `/` and `.` on both sides, so `wb23a1245`, `WB 23A 1245` and `wb-23a-1245` all find `WB-23A-1245`. Partial numbers match anywhere in the number.
- **The filtering happens in the database.** The old approach downloaded every active ride and filtered in the browser, which gets slower with every bus that starts running. The repository query only reads *active* rides whose bus number matches, joins the bus in the same query (no extra query per ride), and returns at most **20** rows.
- **Two small caches, both with short lifetimes:**
  - `BusSearchCache` (server) — 5s per query, max 500 entries, no extra dependency. It is **cleared whenever a ride starts or ends**, so a bus that just started or stopped never shows up stale.
  - A per-tab cache in `index.js` — 15s per query, so retyping the same number is instant.
- **Old results never linger.** Every new keystroke or search wipes the results area immediately, cancels the previous request (`AbortController`) and bumps a sequence number, so a slow earlier response can never draw over a newer search. Switching tabs cancels any pending bus search too.
- Public endpoint, same access level as `/api/ride/active`.

> ⚠️ `LIKE '%text%'` can't use a normal database index, so the speed-up comes from only reading active rides and capping the result count — which is small for this app. Single-instance caveat applies to `BusSearchCache` exactly as it does to `ActiveRideCache`.

---

## 🕒 Upcoming Scheduled Buses

### The problem
`BUS1` leaves **A** for **D** at 11:00. A passenger searches A → D at 10:55. Nothing is running yet, so live search used to answer only *"No active buses"*, even though a bus was five minutes away.

### What it does now
The Live Buses search also asks `GET /api/routes/upcoming` and shows a **🕒 Upcoming scheduled buses** box under the live results (or under the "no bus is running right now" message):

| Badge | Meaning |
|---|---|
| 🟢 **Due in 4 min** | The bus reaches the passenger's stop within about 5 minutes |
| 🔵 **In 25 min** | A later scheduled bus (up to 5 are listed, next 3 hours) |
| 🟠 **Scheduled 12 min ago, not live yet** | Its time has passed, but no live ride is on that route: not started, delayed, or the driver is not using the app (shown for up to 30 minutes) |

If nothing is due in the next 3 hours the single next departure is still shown, for example tomorrow's first bus (marked *Tomorrow*). The box refreshes every minute while the page is open, and **live buses and suggestions can appear together** (the live ones first, then what is scheduled next).

### How the time at your stop is worked out
It uses only data the admin already enters. A route's **departure times** (Routes tab → timetable) are daily times from the route's first stop **in its running direction** (the admin-entered source depot → destination depot, not the Excel row order). There is no per-stop timetable, so for a stop further along:

```
time at your stop = departure + (distance from the first stop ÷ average speed) + halts of the stops before it
```

- A stop that is the route's **first stop** shows the exact timetable time. Any other stop shows an estimate marked `~`, plus *"leaves {first stop} at {time}"*.
- Average speed is **30 km/h**, the same figure the home page uses for its live ETA. Halts are each stop's `slack_min`.
- Direction matters: a route only matches when the passenger's A → D goes the same way the route runs and both stops lie inside the route's own start and end.
- The result also shows the **estimated arrival at D**, the distance and stop count, and the route's bus roster.

> ⚠️ **Limits:** a bus is not tied to a departure time. The roster only says which buses run the route, so the box shows *route + time*, not *"BUS1 at 11:00"*. Times at middle stops are estimates, not a published timetable. A route with no departure times registered produces no suggestions (the Depot Routes tab behaves the same).

### Settings (all optional)

| Property | Default | Meaning |
|---|---|---|
| `wimb.schedule.zone` | `Asia/Kolkata` | Time zone the departure times are read in |
| `wimb.schedule.avg-speed-kmh` | 30 | Average speed used for the estimate |
| `wimb.schedule.look-ahead-minutes` | 180 | How far ahead buses are listed |
| `wimb.schedule.late-grace-minutes` | 30 | How long a missed, not-live bus is still shown as late |
| `wimb.schedule.max-upcoming` | 5 | Most upcoming buses listed |

Set them in `application.properties` or as environment variables (`WIMB_SCHEDULE_AVG_SPEED_KMH` and so on).

Files: `UpcomingBusService`, `UpcomingBusController`, `UpcomingBus` (Java); `static/js/upcoming-buses.js` (the box, builds its own container) and a few lines in `index.js`. The endpoint sits under `/api/routes/**`, so `SecurityConfig` needed no change.

---

## 🧪 Testing Without a Bus (Simulate Location)

Real GPS on a laptop rarely fires, and even when it does it reports your desk, not a point on the route. The driver's ride screen therefore has two tabs:

| Tab | What it does |
|---|---|
| **📡 Live GPS** | Normal behaviour — the browser's real GPS is sent as the bus location. |
| **🧪 Simulate location** | Pick a stop from the route, or slide toward the next stop. That position is sent exactly like a real GPS fix, and real GPS is **ignored** until you switch back. |

In the Simulate tab:
- **Stop picker** — "bus is at / just after stop *n*" (the stops between the ride's start and destination).
- **Always in the ride's direction.** If the driver starts **A → B** but the route's Excel sheet lists the stops **B → A**, the picker, *Next stop* and the Current stop card still run A → B (and *Next stop* never walks the wrong way). The page asks the server for the stops between the ride's two ends, which come back already in the right order, and reorders them itself if that request ever fails. A resumed ride works the same way.
- **Slider (0–100%)** — interpolates between that stop and the next one.
- **⏮ Prev stop / Next stop ⏭** — jump to the neighbouring stop and send immediately.
- **📍 Send this location now** — posts right away, bypassing the throttle.
- The 10-second heartbeat keeps re-sending the simulated point so the bus doesn't look offline; switching back to **Live GPS** drops the fake position.

The **Current stop position** card above the tabs reflects whichever mode is active: in Simulate it mirrors the picker/slider, in Live GPS it shows the nearest stop (within 150 m = "At …", otherwise "Near … · 1.2 km away").

**Quick test:** start a ride on the driver page → open the Simulate tab → open `track.html` for that ride (or search the bus number) in another window → press *Next stop* — the bus should move on the passenger page within a couple of seconds.

---

## 🔑 Driver Verification (Depot Codes)

Drivers don't get individual accounts. Instead, each **depot** (e.g. Alipurduar, Siliguri, Cooch Behar) has one shared code, managed entirely by the admin through an Excel upload — no code changes, no restart.

### How it works
```
Driver opens driver.html     ("Loading…" while depots/routes load)
        │
        ▼
Enters bus number + picks depot + enters that depot's code  ──►  POST /api/driver/verify
        │                                                  │
        │                                     DriverAccessService checks
        │                                     depot_name + code against
        │                                     the uploaded Excel file
        │                                                  │
        │                                                  ▼
        │                                     DriverTokenService issues a
        │                                     token (stored in Redis,
        │                                     ~12h TTL, tied to the bus
        │                                     number entered)
        ▼
Token saved in the browser (localStorage) for the ride actions that
follow. Login is asked for again every time the page is opened — a
refresh goes back to the login step, it does not skip it.
        │
        ▼
Bus already has a running ride?
   yes ► straight back into the running ride ► live ride screen ► Stop Ride
         (a bus runs one route, so there is nothing to choose)
   no  ► new-ride form (route, start, destination)
        │
        ▼
Every ride action (start / location / cancel) sends the token in the
X-Driver-Token header. The server checks the token resolves to the
same bus number the request claims to control.
```

> 🏢 **Linking the bus to its depot:** a successful login also attaches the bus to the depot it logged in with (`DepotService.claimBusForLogin`), so a bus that is genuinely running always shows on that depot's dashboard — nobody has to pre-assign it. A bus with no depot is attached, a bus already in that depot is left alone, and a bus that belongs to **another** depot is never moved (a warning is logged). A problem here never blocks the driver's login. See [Depot Dashboard](#-depot-dashboard).

### Depot codes Excel format

| depot_name | code |
|---|---|
| ALIPURDUAR | 101 |
| SILIGURI | 201 |
| COOCHBEHAR | 301 |

- Uploaded from the admin panel's **Depot Codes** tab
- Accepts `.xlsx`, `.xls`, or `.xlsm` — Apache POI's `WorkbookFactory` reads the actual file signature, not just the extension
- Each upload **replaces** the entire depot list (not merged)
- Stored on disk outside the build, at the path set by `wimb.depot.file.path` — so it survives restarts but doesn't need a rebuild to change
- The admin panel can also download a ready-made example file to fill in and re-upload

> 💡 This protects the write endpoints themselves (`/api/ride/start`, `/api/ride/location`, `/api/ride/cancel/**`), not just the driver page — even if someone finds the URL directly, they can't start or move a ride without a valid token.

---

## 🛡️ Login Rate Limiting & CORS

### Why
A depot code is one short secret shared by a whole depot, so without limits it could be guessed by trying codes in a loop against `POST /api/driver/verify`.

### How it works
Only **failed** attempts are counted, in three ways. Tripping **any** of them blocks that key for the lockout time:

| Counter | Default | Stops |
|---|---|---|
| Per client IP | 10 failures / 10 min | one machine hammering the endpoint |
| Per depot (any IP) | 40 failures / 10 min | an attacker rotating IPs or faking headers |
| Per depot + bus | 8 failures / 10 min | guessing the code for one specific bus |

- When locked, the endpoint answers **HTTP 429** with a `Retry-After` header and `{ "error": "...try again in about N minutes.", "retryAfterSeconds": N }`. The driver page already shows `error` in its alert. A locked client is refused *before* the code is even checked, so it learns nothing.
- A correct login does **not** reset the counters, so someone holding one valid code can't wash their failures between guesses.
- The depot code is compared in **constant time**, and over-long inputs are rejected with 400.
- Counters live in memory and are cleaned up every 5 minutes (per instance, like `ActiveRideCache`; move to Redis if you run several instances).
- **Trade-off:** because of the per-depot limit, someone who keeps failing on purpose can lock that depot's drivers out for the lockout time. That is deliberate and short-lived; tune the numbers below.

### Client IP behind a proxy
On Render, `getRemoteAddr()` is the proxy, so the real IP comes from `X-Forwarded-For`. That header is only trusted when the connection comes from an internal/private address (a client connecting straight from the internet can't fake its IP), and the entry `TRUSTED_PROXY_HOPS` from the **right** is used (default `1` = Render alone; use `2` if a CDN sits in front too). When a lockout happens the IP is written to the log (`Driver login locked out: ip=...`), so you can confirm real client IPs (not the proxy's address) are showing up.

| Variable | Default | Meaning |
|---|---|---|
| `LOGIN_WINDOW_SECONDS` | 600 | Period failures are counted over |
| `LOGIN_LOCKOUT_SECONDS` | 900 | How long a tripped key stays blocked |
| `LOGIN_MAX_FAILURES_PER_IP` | 10 | Failures allowed per IP |
| `LOGIN_MAX_FAILURES_PER_DEPOT` | 40 | Failures allowed per depot |
| `LOGIN_MAX_FAILURES_PER_BUS` | 8 | Failures allowed per depot + bus |
| `TRUSTED_PROXY_HOPS` | 1 | Trusted proxies in front of the app |

### CORS
The real app's pages are served by this same server, so browsers never need CORS for them. Cross-origin access is therefore **off by default**. For development with a separate front-end (e.g. VS Code Live Server) set `CORS_ALLOWED_ORIGINS=http://localhost:5500,http://127.0.0.1:5500`. Origins must be exact: `*` is rejected at startup because these mappings allow credentials. (The `/ws` WebSocket endpoint stays open to any origin on purpose: it only carries the same public bus data as `/api/ride/active/all`.)

---

## ✨ Splash Screen

The blue logo splash used to play on **every** load of `index.html`, so pressing Back from the tracking page showed it again and hid the page for about two seconds. It now behaves like an app launch screen:

| Situation | What you see |
|---|---|
| First load in a browser session (new tab, app launch) | The splash, about **1.5 s** (0.5 s if the device asks for reduced motion) |
| Back from the tracker, reload, or coming from another page in the same session | **No splash** — the page appears at once with a short 0.25 s fade |
| Page restored from the browser's back/forward cache | Page exactly as you left it, no splash |

**Details**
- The splash can be skipped: tap it, or press any key.
- The "already seen" flag is `sessionStorage["wimb_splash_seen"]`. It is set when the splash starts, so leaving during the splash still counts, and it is cleared when the tab is closed, so the next visit shows the splash again.
- A small script in `<head>` decides this **before the first paint**, so a returning visit never flashes the blue screen.
- If storage is blocked (some private modes), the splash simply shows as before.
- To see the splash again while testing, open `/index.html?splash=1` (or close the tab).

Files: the `<head>` script and `html.no-splash` rules, and the splash script at the bottom of `static/index.html`. No Java changes.

---

## 👆 Tap Anywhere on a Bus Card

On the passenger home page, a bus result card used to open the tracker only when the small **Track Bus** button was hit — easy to miss on a phone. Now **the whole card is the tap target**.

| Where | Behaviour |
|---|---|
| **Live Buses** search results (source → destination) | Tap anywhere on the card → `track.html` for that ride |
| **Bus Number** search results | Same |
| **Recent-search quick cards** | Were already fully tappable (unchanged) |
| **Upcoming scheduled buses** | Not trackable (no live ride yet), so no tap action |

**Details**
- The card calls the same `track(routeKey, rideId, routeCode)` function as the button, so the opened page and URL are identical.
- A click that lands on the **Track Bus** button (or any link/button inside the card) is left to that element — no double navigation.
- Dragging to **select text** on a card does not open the tracker.
- Hover (desktop): hand cursor, indigo card border, brighter **Track Bus** button. Press: the card shrinks very slightly, which gives tap feedback on phones.
- **Keyboard / screen readers:** the real **Track Bus** `<button>` remains the one focusable control. The card itself is deliberately not focusable, because a button nested inside a "link" card is confusing for assistive technology.

Files: `renderBusCards()` in `static/js/index.js` (the click handler) and the `.bus-card-clickable` rules in `static/index.html`. The admin *Active Buses* cards (`admin-buses.js`, **View on Map**) are unchanged.

---

## 📱 The Tracking Page

`track.html` + `js/track.js` — what a passenger sees after tapping **Track Bus** (or anywhere on a bus card). It is laid out like a train-tracker app and works the same on a phone and a desktop (content is centred and capped at 600px wide).

```
┌──────────────────────────────────────────────┐
│ ←  FALAKATA → ALIPURDUAR      ● LIVE     ⋮   │  header (⋮ = theme, refresh, share link)
│ [🚌 WB-12-3456] [⏰ Alarm] [📍 My location] [🎯 Find bus] │  chips
│ Arrival     Today - Oct 18, Sun     Departure│  sticky column heads
├──────────────────────────────────────────────┤
│  12:31 PM  ●  Dhaba Shila Bristi    12:33 PM │  passed stop: actual times
│  Arrived   ┃  0.2 km                Halted 2 min
│  12:49 PM  ●  Balurghat   ● Here    12:51 PM │  bus is here
│  Here      🚌 0.7 km                Halt 2 min
│  1:05 PM   ●  Assam More            1:05 PM  │  upcoming stop: estimates
│  in 16 min ┃  1.2 km                         │
├──────────────────────────────────────────────┤
│ ═  At Balurghat                        ( ↻ ) │  bottom sheet (tap to open)
│    Updated just now · GPS ±10 m              │
└──────────────────────────────────────────────┘
```

### Timeline columns
| Column | Upcoming stop | Current stop | Passed stop |
|---|---|---|---|
| **Arrival** (left) | Estimated clock time and *"in N min"* | Time the bus arrived (or *Here*) | Time the bus actually arrived |
| **Departure** (right) | Estimated arrival + the stop's scheduled halt, and *"Halt N min"* | Expected departure | Time the bus actually left, and *"Halted N min"* if it waited a minute or more |

There is no timetable in the system, so times are **estimates** (shown with a `~` when the driver's GPS has gone quiet) until the bus has actually been seen at or past a stop.

### How the ETA is worked out
- **Speed:** learned from the bus's real progress along the route over the last ~6 minutes, blended towards a 30 km/h default and kept between 12 and 55 km/h so a single odd reading can't distort every stop.
- **Halts:** the scheduled halt (`slack_min` in the route Excel) of every stop between the bus and the target is added.
- **Stable clock time:** the arrival clock time is fixed to the last GPS fix, so it only changes when the bus reports a new position; the *"in N min"* part counts down between fixes (refreshed every 30 seconds).
- **No signal / off route:** with no recent GPS the ETAs are dimmed and marked `~`; while the bus is off the route with no known position, no ETAs are shown.
- The summary strip above the list shows the ETA to **your boarding stop** and to the **destination**.

### Arrival and departure times we actually saw
The page records, from live fixes, **when the bus first reached each stop and when it left it**, and keeps showing both on every stop the bus has passed. A stop the bus drove straight past between two fixes gets the same time for both. The record is saved in the browser (`localStorage`, key `wimb_p:<rideId>`), so it survives a reload; only the current ride's record is kept. If the page is reopened after the bus has left a stop it had seen it arrive at, the departure is estimated as arrival + the scheduled halt.

> ⚠️ A stop the bus passed **before the passenger first opened the page** has no record and shows "—". Filling those in needs the server to return the ride's location history; see the roadmap below.

### Bottom status sheet
Collapsed it shows the headline (*Running · next X*, *At X*, *Arrived X*, *Off route*, *Waiting for bus location…*), *"Updated 12s ago"* and the round **reload** button. Tap the handle or the headline to open: start → destination with a progress bar, **Next stop** (distance and ETA), **Crossed** (last stop passed and the time it left), a coloured status banner (*Running · ~32 km/h*, *At a stop*, *No GPS update for 3m*, *Trip complete*) and shortcuts for **My location** and **Share**.

### Reload button and the short-lived cache
The tracking page used to ask the server for the bus position every few seconds whenever the live socket was quiet. Now automatic refreshes read from a small cache in the browser (`sessionStorage`) instead, so many people watching one bus put much less load on the server. The **↻ button** (bottom sheet, and *Refresh now* in the ⋮ menu) always skips every cache.

| Data | Automatic refreshes reuse it for | Reload button |
|---|---|---|
| Bus position (`/api/location/last-loc/{id}`) | 15 seconds — refreshed by every live push too | Fetches fresh (`cache: "no-store"`) |
| Ride info (`/api/ride/active/all`) | 30 seconds | Fetches fresh |
| Route stops, route split | 10 minutes (rarely change) | Cleared, re-fetched next time |

The button spins while loading, locks for 3 seconds afterwards so it can't be spammed, nudges the live socket to reconnect if it had dropped, and shows *"Couldn't refresh · showing last known"* if the server can't be reached. A page reopened within 15 seconds paints the cached position immediately without a request. Because admin route edits can take up to 10 minutes to appear on a page that is already open, pressing reload picks them up straight away.

### Alarm
Tap **⏰ Alarm** to be told when the bus is about **5 minutes** from your boarding stop (or from the destination once the bus is past your stop). It shows a message on the page, vibrates the phone if it can, and sends a browser notification if you allowed them. It is a one-shot alert and **only works while the tracking page stays open** — real background push notifications are still on the roadmap.

### Other controls
- **⋮ menu:** *Light / Dark mode*, *Refresh now*, *Share bus link*. The theme is remembered in the browser; the page starts in dark mode unless you chose light.
- **🎯 Find bus:** scrolls the bus back to the middle of the screen.
- **📍 My location:** opens the existing show-my-location / send-to-a-friend panel, see [Use My Location](#-use-my-location-passenger).
- **Share:** the phone's share menu with this tracking link (copies the link on browsers without one).

Files: `static/track.html` (layout and both themes), `static/js/track.js` (live data, ETA, cache, reload, alarm, recorded times), `static/js/geo-utils.js` (my-location helpers). Covered by `tests/js/track.test.js`, `track-eta.test.js` and `bus-marker.test.js`.

---

## 📍 Use My Location (Passenger)

Optional, and only when the passenger taps it: the browser shows its own permission prompt, and nothing happens if it is refused.

- **Home page:** the crosshair button in the **From** field finds the stop nearest to you and puts it in the field (in capital letters, like the autocomplete). It says how far away the stop is, ignores stops more than 20 km away, and flags a rough location (accuracy worse than 2 km) as approximate.
- **Tracking page, 📍 My location chip → card, Show:** tap **Show** to see *"You are near BRAVO (350 m). The bus is about 3.2 km from you (straight line)."* Your nearest stop gets a **You are here** badge on the timeline, and the distance keeps updating as you and the bus move. Tap **Stop** to turn it off. Only you see this.
- **Tracking page, 📤 Send my location to a friend:** opens the phone's share menu (WhatsApp, SMS, anything installed) with a ready message: a Google Maps link to your exact position, your nearest stop, how far the bus is from you, and the link to this bus's live tracking page. If the browser has no share menu (most desktops) or blocks it, **WhatsApp** and **Copy message** buttons appear instead. If location wasn't switched on yet, tapping the button asks for it first. Closing the share menu is not treated as an error.
- **Privacy:** showing your location happens only inside your browser. The page downloads every stop with its coordinates (`GET /api/routes/all-stops`, public) and works out the nearest one itself. Sending to a friend is something you start yourself: the message goes through the app **you** pick, to the person **you** pick. Neither action sends your location to our server, and nothing is stored.
- **Helpful messages:** denied permission, no GPS signal, timeout, a browser without location support, and a non-https page each give a plain-language message with what to do. Location only works over **https** (or localhost), which your Render site already uses.

Files: `static/js/geo-utils.js` (shared helpers and the share message), `index.html` / `index.js` (button), `track.html` / `track.js` (card, badge, sharing), `StopPoint.java` and `RouteController` (the stop list endpoint). Covered by `tests/js/geo.test.js` and `StopPointTest`.

---

## 🔌 When Redis Is Down

### The problem
During a Redis outage passengers and admins saw **no buses**, even though the buses were still running and their last locations were in the database. Two things caused it:
1. **Driver tokens lived only in Redis.** With Redis down a driver could not log in, and every location update was rejected because its token could not be looked up. The bus went silent, then was hidden as a ghost.
2. **Every read waited on Redis.** A search reads the last location of every active ride, and each call to an unreachable Redis blocked for its 2-second timeout, so a search took many seconds and showed nothing.

### What it does now
- **`RedisCircuitBreaker`:** after one failed Redis call, Redis is skipped for 30 seconds (`REDIS_CIRCUIT_COOLDOWN_SECONDS`), then one trial call decides whether it is back. No more per-bus 2-second waits. The Redis connect timeout is also cut to 1 second.
- **`LastLocationCache`:** this server remembers the newest location of every running ride in memory, whether or not Redis works.
- **`LatestLocationResolver`:** answers "where is this bus?" for search, the live lists, the admin grid and the tracking page: **Redis and memory, the newer one wins** (so a bus never jumps backwards after an outage), and if neither has anything, **the newest row in the database**.
- **`DriverTokenService`:** tokens are kept in memory as well as Redis (memory is checked first, which also saves a Redis call on every GPS update). Drivers can log in and keep sending locations with Redis down.
- Location updates were already saved straight to the database when Redis is unreachable; that is unchanged.

### What you will see during an outage
Running buses stay in search and on the admin grid at their last known position, and keep moving as drivers keep sending. `Redis unavailable ... skipping Redis for 30s` appears in the log once, and `Redis is reachable again` when it recovers.

### Limits
- Memory is lost if the server restarts during the outage. After that, a bus is shown at its last position **in the database**, which can be up to 10 minutes old (locations are copied from Redis to the database every 10 minutes). A ride started less than 10 minutes before such a restart has no database row yet, so it stays hidden until its next update arrives.
- A token issued while Redis is down exists only in memory, so after a restart in that same outage the driver logs in again.
- All of this is per server instance, like the other in-memory caches.

---

## 🧹 Location History Clean-up

### How locations are stored
Each GPS update from a driver goes to **Redis** first (fast), and is pushed to passengers over WebSocket. A job copies the Redis points into the **PostgreSQL** `location` table every 10 minutes, and again when a ride ends or is replaced. If Redis is unreachable, the point is saved straight to PostgreSQL instead, so nothing is lost. (Some old log messages and method names say "MySQL"; the database is PostgreSQL.)

### The problem
That table only ever grew. One bus sending every 10 seconds adds thousands of rows a day, and a hosted free-tier database is small. Passengers only ever need the **current** position.

### What it does
- Every night at **03:30 India time**, `LocationRetentionScheduler` deletes location rows **older than 30 days** (`LOCATION_RETENTION_DAYS`; `0` turns it off).
- It deletes in batches of 5,000 (`RETENTION_BATCH_SIZE`), at most 200 batches a night (`RETENTION_MAX_BATCHES`), so the first clean-up of a large old table may take a few nights and never holds one huge transaction.
- It **never** deletes rows of a ride that is still ACTIVE.
- The schema is untouched: no migrations, `ddl-auto=update` stays as it was.

| Variable | Default | Meaning |
|---|---|---|
| `LOCATION_RETENTION_DAYS` | 30 | Days of GPS history to keep; 0 = never delete |
| `RETENTION_BATCH_SIZE` | 5000 | Rows per delete statement |
| `RETENTION_MAX_BATCHES` | 200 | Most statements per nightly run |
| `RETENTION_CRON` | `0 30 3 * * *` | When it runs |
| `RETENTION_ZONE` | `Asia/Kolkata` | Time zone for the schedule |

To see the table size, run in the Neon SQL editor: `SELECT count(*) FROM location;`

---

## 📱 Driver App (Background GPS)

### The problem
The driver page runs in a browser tab. When the phone locks or the driver switches apps, the browser pauses GPS and the page, so the bus quietly stops updating. A web page cannot fully prevent this (the screen wake lock only helps while the screen stays on).

### What changed
- **`native-gps.js`** gives the driver page one GPS source for both worlds: the browser's `watchPosition`, or, inside the Android app, a background-location plugin that runs a **foreground service** (visible "ride active" notification) so location keeps flowing with the screen off.
- **`driver-app/`** is a small Capacitor project that wraps the same `/driver` page as an Android app. No server changes: same login, ride and location endpoints. Build steps and phone settings are in [`driver-app/README.md`](driver-app/README.md).
- **Honest tracking in a browser too:**
  - A notice on the ride screen says whether background tracking is on (green, in the app) or that the browser pauses GPS when the phone locks (amber).
  - When the page comes back after more than 20 seconds in the background, the GPS watch is restarted and the pause is noted ("Last pause: 3 min at 14:05").
  - If the GPS has not produced a new fix for 30 seconds, the status says so ("No new GPS fix for 2 min: passengers see your last known position") instead of claiming "Sharing live location" while the heartbeat re-sends an old point.
  - Closing or refreshing the tab mid-ride asks for confirmation (browser only).

> The Android app has **not been built or tested yet**; follow "First test" in `driver-app/README.md`. The browser-side changes work without it and are covered by tests in `tests/js/native-gps.test.js`.

---

## ✅ Automated Tests

Three layers, from "always runs" to "opt in":

| Layer | Command | Needs | What it covers |
|---|---|---|---|
| **Java unit tests** | `./mvnw test` | nothing but Maven | Login rate limiter (per IP / depot / bus, lockout expiry), client-IP resolution (spoof-proof `X-Forwarded-For`), the driver login flow through `DriverAuthController` (200 / 400 / 401 / 429), ghost-ride tracker, bus-search cache, bus-number normalisation (including SQL wildcards), startup password check, CORS config, **return-route rules** (`ReverseRouteLogicTest`: codes, names, stops reversed, distances recalculated), **Route Finder rules** (`RouteFinderLogicTest`: matching *From → To*, validation of edited stops, bus / time cleaning) |
| **Browser-script tests** | `npm test` (or `node tests/js/run-all.js`) | Node 20+, no `npm install` | The passenger tracking logic in `track.js`: where the bus is (`locateBus`: at a stop, between stops, off route, GPS-accuracy radius, backwards-wobble filter), timestamp parsing (run in India time on purpose), the per-stop ETA (speed learning, halts), the short-lived cache and the reload path, the recorded arrival / departure times, the bus marker, distance maths; plus search normalisation and the driver page's distance and route-label helpers |
| **Extra tests (opt in)** | `./mvnw test -Pextra-tests` | Maven, downloads H2 and the build-helper plugin | `RideRepository.searchByBusNumber` against an in-memory H2 database, the real `SecurityConfig` rules (public vs admin, login, CSRF exemptions) through `MockMvc`, and `RideService`'s auto-end / search-hiding logic with Mockito |

### How the browser tests work
`tests/js/load-page-script.js` runs a page script (for example `track.js`) inside a Node `vm` sandbox with a fake `document`, `window` and `fetch`, so its functions can be called directly. The scripts themselves are not changed or exported for testing.

### Where things live
```
src/test/java/...        Java unit tests (always run)
src/test-extra/java/...  extra tests (only with -Pextra-tests, so they can never break a normal or Docker build)
src/test-extra/resources/application.properties   H2 + dummy settings used ONLY by the extra tests
tests/js/                browser-script tests (Node's built-in test runner)
.github/workflows/tests.yml   runs all three layers on every push / pull request
```

- Java tests must live in `src/test/java/...`, **never** under `src/main/java`: JUnit is a test-scope dependency, so a test file in `src/main` fails the build with `package org.junit.jupiter.api does not exist`.
- The Docker build uses `-DskipTests`, so tests never affect deployment.
- `WhereIsMyBusApplicationTests` (a context-loads test that needed a real database and failed on every `mvn test`) was replaced by `WhereIsMyBusApplicationIT`, which is never run automatically. Run it by hand against a throwaway database only.
- In CI the extra-tests job has `continue-on-error: true` until you have seen it pass once; then delete that line so it counts.

> The extra tests use Spring Boot 4's test packages (`org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest`, `org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest`). If an import or a test fails when you first run the profile, fix it there: it cannot affect the normal build.

---

## 👻 Ghost Rides (Auto-End)

### The problem
A driver who closes the tab, loses signal or runs out of battery never presses *Stop Ride*, so the ride stayed ACTIVE forever and passengers kept seeing a bus that was not running.

### How it works
`RideActivityTracker` remembers, in memory, when each ride last sent a location (no database or Redis call). Two time limits apply:

| Silent for | What happens |
|---|---|
| more than **5 min** (`RIDE_STALE_AFTER_SECONDS`) | The ride is **hidden** from passenger live search and bus-number search. If the driver's location starts arriving again, it **reappears by itself**. The tracking page still warns after 2 minutes (`STALE_AFTER_SEC` in `track.js`). |
| more than **30 min** (`RIDE_AUTO_END_AFTER_SECONDS`) | `StaleRideScheduler` **ends the ride** (status `ENDED`). Its stored end time is when the bus was last heard from, not "now". |

- The cleanup job runs every minute (`RIDE_CLEANUP_INTERVAL_MS`, first run 30 seconds after startup). Each run re-checks a ride just before ending it, so a location that landed a moment ago always wins.
- **After a restart** the in-memory tracker is empty, so it is refilled from each ride's newest stored location. Until then a ride with no known time counts as live, so a restart never hides every bus at once.
- **The driver is still taken back into a hidden ride:** `/api/ride/active/all` keeps listing silent rides (with `stale: true` and `silentSeconds`), so a driver who reopens the page is taken straight back into their ride, and the admin grid still sees it. The admin card shows a red **No signal N min** badge instead of green *Active*.
- Safety checks: stale time below 30 seconds is raised to 30, and the auto-end time must be larger than the stale time (otherwise it is set to double).
- Single instance only, like `ActiveRideCache`; with several instances this would need to move to Redis.

| Variable | Default | Meaning |
|---|---|---|
| `RIDE_STALE_AFTER_SECONDS` | 300 | Silence before a ride is hidden from passengers |
| `RIDE_AUTO_END_AFTER_SECONDS` | 1800 | Silence before a ride is ended automatically |
| `RIDE_CLEANUP_INTERVAL_MS` | 60000 | How often the cleanup job runs |

> ⚠️ Keep the stale time well above the driver's send interval (about 10 seconds). Rural routes have dead zones, so very short limits would hide buses that are only briefly out of signal.

---

## 📢 Notices & Driver Reports

Linked features that move information between drivers, passengers, depots, the admin and the passenger banner:

```
 DRIVER                         ADMIN                            PASSENGER
 ⚠️ Report an issue  ───►  📥 Driver Reports tab
 (breakdown, blockage,        review · status · note
  new route, other)                  │
        ▲                            │ Publish as notice (edit, then confirm)
        │ status + reply             ▼
        └──────────────────  📢 Notices tab  ───────────────►  banner on the home page
                              (or post one directly)
```

### 1. Notices (admin → passengers)

The admin posts a notice from the **Notices** tab and it appears as a banner at the top of `index.html`.

| Field | Notes |
|---|---|
| Title / message | Required. Max 100 / 500 characters. Always shown as plain text (HTML is escaped). |
| Severity | **Info** (blue), **Warning** (amber) or **Critical** (red). Critical notices cannot be dismissed by a passenger. |
| Route code / bus number | Optional. Shown as a small tag on the banner; informational only, it does not filter who sees the notice. |
| Auto-remove after | 1 hour to 7 days, or never. Stored as a **relative number of hours**, so the admin's and the server's time zones can never disagree. |

- **Manage:** hide (keeps it, takes it off the banner), show again, or delete. Status reads *Live*, *Hidden* or *Expired*.
- **Passenger side:** `js/notices.js` asks `GET /api/notices/active` when the page loads and every 60 seconds. The most severe notices come first, newest first within a severity. Info and Warning notices can be dismissed for the current browser session (`sessionStorage`); nothing else is stored in the browser.
- **Public endpoint returns only what a passenger needs** (no active flag, no expiry internals).

### 2. Driver reports (driver → admin)

Once a driver is logged in (bus + depot code verified), a floating **⚠️ Report an issue** button opens a short form.

| Report type | Typical use |
|---|---|
| 🔧 Breakdown / bus issue | Bus broken down, delayed, unable to run |
| 🚧 Road blockage / diversion | Road closed, bridge down, flooding, diversion |
| 🗺️ New route / stop request | Suggest a new route or an extra stop |
| 💬 Other | Anything else (free text) |

Each report also has an optional **place / route** line and a **details** box (5 to 1000 characters). Text only for now, no photos.

- **Who sent it:** the bus number comes from the driver's `X-Driver-Token`, never from the request body, so a driver cannot file a report as another bus.
- **Spam limit:** at most **5 reports per bus per hour** and **20 per bus per day** (HTTP 429 after that).
- **Status the driver sees:** *Sent*, *Under review*, *Admin needs more info (contact your depot)*, *Approved*, *Rejected*. The driver also sees the **reply the admin writes for them** (next bullet). The admin's *internal note* is **never** sent to the driver app.
- **Admin reply (read in the app):** under the status, a green **💬 Reply from admin** box shows what the admin wrote (what information is needed, why a request was rejected, the next step) with the time it was sent. A reply the driver has not opened yet carries a red **NEW** tag, and the **⚠️ Report an issue** button shows a red count of unread replies. The count is checked when the driver logs in and then once a minute while the app is open and visible; opening the report list marks everything as read. "Read" is remembered in the browser only (`localStorage["wimb_rpt_seen"]`), nothing extra is stored on the server, and an edited reply counts as new again. When a report is *Need info* and has a reply, the status line is shortened to *Admin needs more info*, because the reply says what is needed.

**Admin workflow** (the **Reports** tab, which holds driver, passenger and depot reports):

```
NEW ──► UNDER_REVIEW ──► NEED_INFO ──► APPROVED
                    └───────────────►  REJECTED
```
- The tab button shows **(N new)** for reports nobody has opened yet, and the list refreshes every minute (it pauses while the admin is typing or has a publish form open).
- Each card has a status picker, an internal note (the driver never sees it), a **💬 Reply to driver** box (max 500 characters, shown in the driver app), **Save** and **Delete**, plus a status filter at the top.
- The reply box appears only on **driver** reports. A passenger has no account to read it, so the API refuses a reply on a passenger report (`400`). Saving **Need info** or **Rejected** with an empty reply asks for confirmation first, because the driver would otherwise see only the status and not why.
- **📢 Publish as notice** opens a form pre-filled from the report (title, message, a suggested severity, expiry). The driver's wording is only a draft, so the admin edits it and confirms. The notice then shows on the passenger banner, carries the bus number as its tag, the report becomes **Approved**, and it cannot be published twice.
- Approving a *new route request* only records the decision. Adding the route is still done in the Routes tab.

### 2b. Passenger reports (passenger → admin)

Passengers can report a problem without logging in: the **⚠️ Report** chip and the **⋮ → Report a problem** item on the tracking page, and a **Report a problem** link in the home page footer. A bottom sheet opens (on the tracking page the bus number and route are already filled in).

| Report type | Typical use |
|---|---|
| 📍 Bus location looks wrong | The map or stop times do not match where the bus really is |
| 🚫 Bus is not running / cancelled | Bus never came, or was cancelled |
| 👤 Driver or staff behaviour | Complaints about conduct |
| 🛠️ Problem with this app | Something in WIMB is broken |
| 💬 Something else | Anything else |

Optional: bus number, route / place, and a **phone or email** if the passenger wants a reply (admin-only, never shown to drivers). Details must be 5 to 1000 characters. There is no passenger account, so there is no status shown back to the passenger.

- **Same inbox as driver reports:** it lands in the admin **Reports** tab with a 🧍 Passenger badge, the contact line, and the same status workflow and **Publish as notice**. (A passenger report with no bus number is stored with the placeholder `-`, and a notice made from it gets no bus tag.)
- **Drivers never see them:** a driver's own list and hourly quota count only `source = DRIVER` reports (old rows with no source count as driver reports), so passenger complaints about a bus never appear in that driver's app or use up their 5 reports an hour.
- **Spam guards** (the endpoint is public, so it is limited three ways): **3 reports per IP per hour and 10 per IP per day** (real IP via `ClientIpResolver`), **10 per bus per hour**, **60 per hour in total**, plus a hidden honeypot field that only bots fill in (they get a fake "sent" and nothing is stored). Over a limit: HTTP 429. Counters are in memory, per instance, like the login limiter. The per-bus and total counts are checked and the report saved under one lock, so a burst of parallel requests cannot get past them.
- The bus number is checked (letters, digits, space, `-`, `/`, `.` only, up to 40 characters) and control characters are stripped.
- Text is always shown escaped, so nothing a passenger types can run as HTML in the admin tab.

> ⚠️ Not covered by automated tests yet. Reports are not de-duplicated, and a passenger cannot attach a photo.

### 2c. Depot requests (depot → admin)

Depot staff send requests from the **📝 Request / report** button on the [Depot Dashboard](#-depot-dashboard). They land in the **same Reports tab**, tagged **🏢 Depot NAME**, and use the same status workflow, internal note, reply and **Publish as notice**.

| Request type | Typical use |
|---|---|
| 🗺️ Add a route | A new corridor the depot wants (start, end, main stops, timings) |
| ✏️ Fix a route | A missing stop, wrong order or wrong name |
| 📍 Add a stop | A new stop between two existing ones |
| 🔧 Bus problem | A bus is off the road or needs attention |
| 💬 Other | Anything else |

- **Who sent it:** the depot name comes from the depot's login, never from the request, so one depot cannot file as another. An optional *related bus* must be one of **that depot's** buses (`400` otherwise).
- **Spam limit:** at most **10 requests per depot per hour** and **40 per depot per day** (HTTP 429 after that).
- **What the depot sees back:** the status (*Sent*, *Under review*, *Needs more info*, *Approved*, *Rejected*) and the **reply the admin wrote**. The admin's internal note is never sent. A reply the depot has not opened yet carries a **NEW REPLY** tag and the header button shows a red count; "read" is remembered in the browser only (`localStorage["wimb-seen-replies"]`).
- **Reply box for depots:** unlike passenger reports, depot reports can be answered, because the depot has a login to read the reply.
- **Not only requests:** every route change a depot makes itself (add, new stops file, new stops, delete) is also written here as an already-**Approved** entry, so the admin has a record of who changed what (see [Depot Dashboard](#-depot-dashboard)).

### 3. Type-to-search route picker (driver)

`js/searchable-select.js` turns the driver's **Route** `<select>` into a search box. The original `<select>` stays in the page, hidden, and stays the source of truth, so the rest of `driver.js` is unchanged.

- Tap: the full list opens (scrolling still works). Type: the list narrows. Every word you type must match, in any order.
- Arrow keys + Enter, Escape to close, and tap-to-choose on touch screens (a scroll is not mistaken for a tap).
- Options are filled in later by `loadRoutes()`; the box follows automatically. After code changes the value (for example, after a ride ends) call `syncSearchable("routeCode")`.
- Reusable: `makeSearchable("someSelectId")` works on any `<select>`.

### Data and security

| Item | Detail |
|---|---|
| Tables | `notice` and `driver_report`, created automatically by `ddl-auto=update` |
| Passenger notices | `GET /api/notices/active` is public (`/api/notices/**` in `SecurityConfig`) |
| Admin endpoints | Under `/admin/**`, so admin login is required; CSRF token is sent as `_csrf` |
| Driver endpoints | Under `/api/driver/**` (already public + CSRF-exempt), authorised by `X-Driver-Token` |
| Passenger endpoint | `POST /api/passenger/reports`: public and CSRF-exempt (`/api/passenger/**` in `SecurityConfig`), protected by the rate limits above |
| `driver_report` columns | `source` (`DRIVER` / `PASSENGER` / `DEPOT`) and `contact` were added; `ddl-auto=update` creates them, old rows stay valid |
| `driver_report` depot column | `depotName` (nullable) holds the depot that sent a `DEPOT` report; the new types `ROUTE_CORRECTION`, `STOP_REQUEST`, `BUS_PROBLEM` are plain strings, so no migration |
| Depot endpoints | `POST` / `GET /depot/api/reports`, under `/depot/**` (depot login + CSRF token required) |
| `driver_report` reply columns | `adminReply` (text the driver sees) and `repliedAt` were added as nullable columns; `ddl-auto=update` creates them, old rows stay valid and simply have no reply |

Files: `Notice`, `NoticeRepository`, `NoticeController`, `AdminNoticeController`, `DriverReport`, `DriverReportRepository`, `DriverReportController`, `PassengerReportController`, `DepotReportController`, `AdminReportController` (Java); `notices.js`, `admin-notices.js`, `driver-reports.js`, `passenger-reports.js`, `admin-reports.js`, `searchable-select.js` (static JS).

> ⚠️ Not covered by automated tests yet. Reports are not de-duplicated (two drivers can report the same blockage), and the notice banner is polled every 60 seconds rather than pushed over WebSocket.

---

## 🏢 Depot Dashboard

Depot staff get their own sign-in and a dashboard at `/depot/dashboard`. It answers the questions the admin used to get by phone — *is my bus running? where is it? can you add this route?* — without the admin being involved.

### Signing in
- On `login.html`, switch **Admin / Depot** to **Depot**, pick the depot and enter its **depot code** (the same code the drivers use, from the depot-codes Excel).
- Behind the scenes the username is `depot:NAME`, the role is `DEPOT` and the password is that depot's code, read when you sign in — so changing a code in the Depot Codes tab applies from the next sign-in. `/depot/**` needs the `DEPOT` role; a depot cannot open `/admin/**`, and can only read its own buses.

### How a bus gets onto a depot's dashboard
A bus belongs to a depot when the admin assigned it **or** when its driver signs in with that depot's code (see [Driver Verification](#-driver-verification-depot-codes)). Nobody has to pre-assign buses; a bus that is running under the depot's code appears by itself.

### 🚌 Buses tab
```
┌────────────┬────────────┬────────────────┬──────────┐
│ Total buses│ Running now│ Not reporting  │  Idle    │   ← counts
└────────────┴────────────┴────────────────┴──────────┘
 [ Search bus number or route… ]  [All] [Running] [Not reporting] [Idle]
 ┌───────────────────────────┐ ┌───────────────────────────┐
 │ WB 23A 1245   ● Running   │ │ WB 74 5566  ● Not reporting│  ← tap a card
 │ Alipurduar → Falakata     │ │ …                          │
 └───────────────────────────┘ └───────────────────────────┘
```
- **Running** = a ride is active and its GPS is fresh. **Not reporting** = a ride is active but no GPS has arrived for more than 5 minutes (`wimb.ride.stale-after-seconds` / `RIDE_STALE_AFTER_SECONDS`, the same rule that hides ghost buses from the passenger search). **Idle** = no ride.
- The list refreshes every 10 seconds and shows a banner if the connection drops.
- **Tap a bus** → a side panel (a bottom sheet on phones) with the route, when the trip started, how long it has been running, the last update, a **live map** with the bus marker (Leaflet + OpenStreetMap tiles, refreshed every 5 seconds, marker turns amber when the bus is not reporting), an *Open in Google Maps* link, and the bus's **last 10 trips**. If the map library can't load, the Google Maps link still works.
- `GET /depot/api/bus?number=…` only answers for a bus **in this depot**; any other number is a `404`, so numbers cannot be probed.

### 📝 Request / report to the admin
See [2c. Depot requests](#2c-depot-requests-depot--admin). The button sits in the header; the panel has the request form on top and **Your requests** (status + the admin's reply) below.

### 🗺️ Routes tab — the depot's own routes
A depot can add and manage routes without waiting for the admin.

| | Routes the depot **added** | Admin-created routes that **start at** the depot | Routes that only **end at** the depot |
|---|:---:|:---:|:---:|
| See / download the stops file | ✅ | ✅ | ✅ (read-only) |
| Edit name, destination, buses, departure times, stops file | ✅ | ✅ | ❌ |
| Delete | ✅ | ❌ (admin only) | ❌ |

- **Add route:** name, where it ends, an Excel stops file (same template as the admin's), optional buses and departure times. The route starts at the depot (a depot cannot create a route for another depot), the route code is **generated** (`ALIPURDUAR_FALAKATA`, then `_2`, `_3`… if taken), and it **goes live immediately**. A tick box adds the [return route](#-return-routes) too.
- **Checked before anything changes:** the sheet must parse, have 2–300 stops, named stops, real coordinates (not 0,0). A bad file is rejected and nothing live is touched; if loading a replacement fails, the old stops are put back.
- **Blocked while a bus is running on the route:** the stops file can't be replaced and the route can't be deleted until the trip ends.
- **Limit:** 50 routes per depot (`MAX_OWNED_ROUTES` in `DepotRouteController`).
- **Audit trail:** adds, new stops files and deletes are written to the admin's **Reports** tab as already-approved entries.

### 🔎 Find route tab
The depot version of the [Route Finder](#-route-finder): it can **look at every route** (passengers can already see them), but can only **edit** the ones in the table above.

### Files
`DepotController`, `DepotService`, `DepotBusDetailService`, `DepotReportController`, `DepotRouteController`, `DepotRouteFinderController`, `RouteAccess` (Java); `templates/depot-dashboard.html`, `js/route-finder.js` (front end).

> ⚠️ The dashboard's own endpoints are not covered by automated tests yet (the route rules they share with the Route Finder are; see [Automated Tests](#-automated-tests)).

---

## 🛣️ Multi-Route Support

Originally WIMB shipped with exactly **one** hardcoded route (`routes/route_APD_FLK.xlsx`, loaded once at startup). Real operation needs many independent routes — different corridors, different stop lists, added and removed over time without a redeploy. That's now a first-class concept.

### How it works

- Every route is a real `Route` record (code, display name, file location) backed by Postgres — not just a derived text string.
- Admin manages routes from the **Routes tab**, same interaction pattern as Depot Codes:
  - **Add** — pick a route code (e.g. `APD_FLK`) + display name (`Alipurduar ⇄ Falakata`) + an Excel file. Adding is additive — it doesn't touch other routes.
  - **Update** — rename a route and/or replace its stop file in place. The route code itself never changes.
  - **Delete** — removes the route from the in-memory cache, deletes its Excel file off disk, and removes the DB row.
  - **Download example template** — a ready-to-edit `.xlsx` with the right headers, same as the depot codes template.
- Drivers now **pick their Route explicitly** before choosing Start Location / Destination (mirrors picking a Depot). The stop pickers are then scoped to only that route's stops — not a global list — which is what makes it safe for the same stop name (a shared junction town, say) to legitimately appear on more than one route without any ambiguity.
- **Who can add routes:** the admin from the Routes tab, and each **depot** for its own routes from the [Depot Dashboard](#-depot-dashboard). A `Route` has an optional `ownerDepot` (set when a depot created it; empty for admin-created routes) which decides who may edit or delete it.
- Registered route file paths are **normalized at load time** (forward slashes, regardless of the OS they were originally saved on) — a route added during local development on Windows still loads correctly once deployed to a Linux container.

### Route Excel format (same shape, whichever route it's for)

| stop_order | stop_name | latitude | longitude | distance_km | slack_min |
|:---:|---|:---:|:---:|:---:|:---:|
| 1 | Alipurduar | 26.4799 | 89.5355 | 0 | 0 |
| 2 | Alipurduar Chowpathy | 26.48083 | 89.526 | 1.5 | 2 |
| 3 | Sonapur | 26.494 | 89.368 | 10.5 | 2 |
| 4 | Falakata | 26.51721 | 89.20694 | 15 | 0 |

- Accepts `.xlsx`, `.xls`, or `.xlsm`, same as depot codes
- Admin-added routes are stored on disk at `wimb.route.dir` (default `data/routes/`), outside the build
- The original `routes/route_APD_FLK.xlsx` still loads at startup exactly as before, under a fixed internal key — nothing that already worked was disturbed by adding this

### Rides know their route

`Ride` stores the `routeCode` it actually runs on (set from the route the driver picked, and returned in `ActiveRideResponse`). `track.html` and the driver's Simulate tab use it to load the right stop list, so rides on admin-added routes resolve correctly, not just the legacy one. Rides started before this was stored (or with a blank code) fall back to the legacy route.

---

## 🔁 Return Routes

Passengers search *from A to B*, and the search matches a route's **source and destination**. So a bus going B → A needs its **own route** — with its own correctly ordered stop list. Doing that by hand for every corridor meant a second Excel file and easy mistakes in the distances. Now it is automatic.

### What happens on upload
Upload (or add, as a depot) a route **A → B**, leave **"Also add the return route"** ticked, and WIMB creates **B → A** in the same step:

| | Route A → B (what you upload) | Return route B → A (generated) |
|---|---|---|
| Code | `APD_FLK` | `FLK_APD` |
| Name | `Alipurduar ⇄ Falakata` | `Falakata ⇄ Alipurduar` |
| Source → destination | Alipurduar → Falakata | Falakata → Alipurduar |
| Excel sheet | your file | **a new sheet, built for you** |
| Buses | the ones you listed | the **same buses** (the same bus runs both ways) |
| Departure times | the ones you listed | **empty** — the way back has its own timetable (Schedule tab) |

### The generated Excel sheet
Stops in reverse order, `stop_order` renumbered 1…n, and `distance_km` measured from the **new** first stop. Coordinates, names and halts stay with their stop.

| stop_order | stop_name | latitude | longitude | distance_km | slack_min |
|:---:|---|:---:|:---:|:---:|:---:|
| 1 | Falakata | 26.51721 | 89.20694 | **0** | 0 |
| 2 | Sonapur | 26.494 | 89.368 | **4.5** | 2 |
| 3 | Alipurduar Chowpathy | 26.48083 | 89.526 | **13.5** | 2 |
| 4 | Alipurduar | 26.4799 | 89.5355 | **15** | 0 |

(The example is the `APD_FLK` sheet from [Multi-Route Support](#-multi-route-support), reversed: 0 / 1.5 / 10.5 / 15 km becomes 0 / 4.5 / 13.5 / 15 km.) The sheet uses the same columns as the downloadable template, so it can be downloaded, checked and re-uploaded.

### Code and name rules
- **Code:** `X_Y` becomes `Y_X` (`A_B` → `B_A`). A code that is not exactly two parts (`COOCH_BEHAR_APD`) gets `_RETURN` added; the admin can type their own return code in the form (the field previews the automatic one). Depot-added routes use `DESTINATION_DEPOT`.
- **Name:** the separator is kept (`→`, `⇄`, `↔`, `to`, `_`, `/`), so `Alipurduar to Cooch Behar` becomes `Cooch Behar to Alipurduar` (and `Toto Para → X` is not split inside the word). A name with no separator falls back to `DESTINATION → SOURCE`.

### It never breaks the upload
The A → B route is saved and live first. The return route is a bonus: if it can't be made, the upload still succeeds and the response says why. It is **skipped** when:
- a route with that code already exists;
- a B → A route already exists under another code (no doubling);
- the source or destination depot is blank, or both are the same place;
- the route has fewer than 2 stops;
- (depots) the depot is at its 50-route limit.

### Keeping the two in step
Editing stops in the [Route Finder](#-route-finder) has an **"Also update the return route"** tick box: the return route's sheet is rebuilt in reverse from the new stops (its name, buses and timetable stay). Replacing a route's whole file from the admin's Routes tab does **not** touch the return route.

### Where it lives
`ReverseRouteLogic` (codes, names, reversing stops: pure, unit-tested), `ReverseRouteService` (creates the route, loads it, saves it), `RouteSheetWriter` (writes the Excel). Used by `AdminRouteController` (upload) and `DepotRouteController` (add).

---

## 🔎 Route Finder

A tab for the **admin** (🔎 Route Finder) and the **depot** (🔎 Find route) to look up the route between two places and update it. Both use one shared script, `js/route-finder.js`.

### Searching
Type **From** and **To** (the ⇄ button swaps them) and press **Search**. Spelling, case and spaces don't matter, and `Falakata` matches `Falakata Bus Stand`. Leave one box empty to list everything that serves that place; **Show all** lists every route.

| Result | Meaning |
|---|---|
| ✅ **Direct route** | Registered as exactly *From → To* |
| ✅ **Passes through both** | Its stops contain *From* and then *To*, in that order (for example *Chowpathy → Sonapur* on `APD_FLK`) |
| ↩ **Runs the other way** | Its stops contain both but in the opposite order: that is the way back for what you searched |
| *Serves …* | Only one place was typed and the route serves it |

Best matches come first (direct, then passing through, then the other way); at most 100 are shown. Each card shows the code, stops, buses, departures, who added it, and whether you **can edit** it or it is **view only**.

### Opening and updating a route
Click a route to open the editor:

- **Details:** name, starts at (admin only), ends at, buses, departure times. *Save details* applies them at once.
- **Stops:** a table of every stop (name, latitude, longitude, distance, halt), with a **live sketch** of the route drawn from the coordinates (so a typo in a latitude is obvious). Per row: ↑ ↓ move, ＋ insert below (starts from the midpoint of its neighbours), ✕ remove. **Spread distances by coordinates** keeps the last stop's distance as the trip length and shares it between the stops in proportion to the straight-line gaps (handy after inserting a stop).
- **Checked as you type**, with the offending row highlighted and the message under the table; the same rules run again on the server: 2–300 stops, a name on every stop, real coordinates (not 0,0), distances that never go backwards, halt 0–180 minutes.
- **Save stops** writes a new Excel sheet from the table, reloads the route and updates the passenger search. Tick **Also update the return route** to rebuild it in reverse in the same save.
- **⬇ Excel** downloads the stored sheet; closing with unsaved changes asks first.

### Rules
| Rule | Admin | Depot |
|---|---|---|
| Search and read every route | ✅ | ✅ |
| Edit details and stops | every route | routes it added, or admin-created routes that **start** at it |
| Change *Starts at* | ✅ | ❌ (it would hand the route to someone else) |
| Update the return route in the same save | ✅ | only if it may edit that route too |

- **Blocked while a bus is running** on the route (`409`): change the stops after the trip ends. Details (name, buses, times) can still be edited.
- **Depot edits leave a record:** each stops change is written to the admin's Reports tab as an already-approved entry.
- A new stop list that fails to load is rolled back: the old sheet stays in use.

### Files
`RouteFinderLogic` (matching + validation, pure, unit-tested), `RouteFinderService`, `AdminRouteFinderController`, `DepotRouteFinderController`, `RouteAccess`, `RouteSheetWriter` (Java); `js/route-finder.js` (shared UI, built only with `textContent`, never `innerHTML`).

---

## 🔐 Admin Security

Admin panel is protected by **Spring Security** using `InMemoryUserDetailsManager`.
**No database required for admin auth** — credentials are supplied via **environment variables**, never hardcoded in `application.properties` or committed to the repo:
```properties
wimb.admin.username=${ADMIN_USERNAME}
wimb.admin.password=${ADMIN_PASSWORD}
```

> 💡 To change credentials, update the `ADMIN_USERNAME` / `ADMIN_PASSWORD` environment variables on your host (see [Deployment](#-deployment)) and restart. No code changes needed.

### Access Control

| URL | Who can access |
|---|:---:|
| `/index.html` `/track.html` `/driver.html` | 🌐 Everyone |
| `/api/ride/active` `/api/ride/search` `/api/ride/active/all` `/api/location/**` `/api/routes/**` | 🌐 Everyone |
| `/api/driver/**` (verify, depots list) | 🌐 Everyone |
| `/api/ride/start` `/api/ride/location` `/api/ride/cancel/**` | 🌐 Public route, 🔑 but requires a valid `X-Driver-Token` header — enforced in the controller, not by Spring Security |
| `/ws/**` | 🌐 Everyone *(WebSocket handshake — same public tracking data as the REST endpoints above, just pushed instead of polled)* |
| `/login.html` | 🌐 Everyone |
| `/admin-buses.html` | 🔐 Admin only |
| `/admin/depots`, `/admin/depots/upload`, `/admin/depots/template` | 🔐 Admin only |
| `/admin/routes`, `/admin/routes/upload`, `/admin/routes/{routeCode}` (update/delete), `/admin/routes/template` | 🔐 Admin only |
| `/api/notices/active` | 🌐 Everyone *(read-only list of live notices)* |
| `/api/driver/reports` | 🌐 Public route, 🔑 but requires a valid `X-Driver-Token` header — enforced in the controller |
| `/api/passenger/reports` | 🌐 Everyone *(rate-limited per IP / bus / overall, honeypot-protected)* |
| `/api/routes/upcoming` | 🌐 Everyone *(read-only scheduled-bus suggestions, covered by `/api/routes/**`)* |
| `/admin/notices/**`, `/admin/reports/**` | 🔐 Admin only |
| `/admin/route-finder/**` | 🔐 Admin only |
| `/depot/dashboard`, `/depot/api/**` | 🏢 Depot staff only (`ROLE_DEPOT`) — a depot only ever sees its own buses and may only change its own routes |

### Depot sign-in
Depots use the same login form (switch to **Depot**). The server receives `depot:NAME` as the username and the depot code as the password, builds the user from the current depot-codes list, and gives it the `DEPOT` role only. All depot identity is taken from this login: request bodies can never name the depot. State-changing depot calls need the CSRF token (`X-CSRF-TOKEN` header), like the admin's.

> On the homepage (`/`), a small bus icon and lock icon in the header link directly to `/driver.html` and `/login.html` respectively — a navigation convenience, not an additional access-control layer (both pages were already public/gated as shown above).

---

## 🔄 Direction Logic
```
sourceOrder < destinationOrder  →  FORWARD  ▶
sourceOrder > destinationOrder  →  BACKWARD ◀
```

A bus is shown to a passenger **only if it has NOT yet crossed their source stop** — computed by comparing the bus's position on the **full route**, not just the searched segment.

---

## 🔗 API Endpoints

<details>
<summary><b>🔑 Driver Verification APIs</b></summary>

#### Get Depot Names (for the dropdown)
```http
GET /api/driver/depots
```
Returns depot names only — never the codes.

#### Verify Depot + Code
```http
POST /api/driver/verify
Content-Type: application/json

{
  "depotName": "ALIPURDUAR",
  "code": "101",
  "busNumber": "WB-23A-1245"
}
```
Returns a token on success, tied to the given bus number for ~12 hours:
```json
{ "token": "a1b2c3d4-..." }
```
| Status | Meaning |
|---|---|
| `200` | Verified, token returned |
| `400` | Missing bus number / depot / code, or an over-long field |
| `401` | Invalid depot or code |
| `429` | Too many failed attempts: locked out. Body has `retryAfterSeconds`, and the `Retry-After` header carries the same value. See [Login Rate Limiting & CORS](#-login-rate-limiting--cors) |


</details>

<details>
<summary><b><img src="src/main/resources/static/images/logo.png" width="18" alt="bus"> Ride APIs</b></summary>

#### Start Ride
```http
POST /api/ride/start
Content-Type: application/json
X-Driver-Token: a1b2c3d4-...

{
  "busNumber": "WB-23A-1245",
  "routeKey": "ALIPURDUAR_FALAKATA",
  "latitude": 26.4799,
  "longitude": 89.5355
}
```

#### Update Location
```http
POST /api/ride/location
Content-Type: application/json
X-Driver-Token: a1b2c3d4-...

{
  "rideId": 5,
  "latitude": 26.494,
  "longitude": 89.368,
  "accuracy": 12.5
}
```

#### Get Active Buses on Route
```http
GET /api/ride/active?source=ALIPURDUAR&destination=FALAKATA
```

#### Search Running Buses by Bus Number
```http
GET /api/ride/search?busNumber=wb23a
```
Public. Returns the same `ActiveRideResponse` shape as the other ride lists, up to 20 matches, exact matches first. Rides that have gone silent are left out. The query is normalised (case, spaces, dashes, `_`, `/`, `.` ignored) and matched with a database query; results are cached server-side for 5s and the cache is cleared whenever a ride starts or ends.

#### Get All Active Buses
```http
GET /api/ride/active/all
```
Public — used by `track.html`, the admin grid and the driver page's check for an already-running ride. Unlike the passenger searches it **includes silent rides**, marked with `"stale": true` and `"silentSeconds": N` (see [Ghost Rides](#-ghost-rides-auto-end)).

#### Cancel Ride
```http
PUT /api/ride/cancel/{rideId}
X-Driver-Token: a1b2c3d4-...
```

</details>

<details>
<summary><b>📍 Location APIs</b></summary>

#### Get Last Known Location
```http
GET /api/location/last-loc/{rideId}
```
> ⚡ Returns from Redis if ride is active, falls back to the database if not buffered. Used as the initial snapshot and as a fallback poll — see the WebSocket topics below for how this data actually arrives moment-to-moment.

</details>

<details>
<summary><b>📡 WebSocket (STOMP over SockJS)</b></summary>

#### Connect
```
new SockJS("/ws")
Stomp.over(socket)
```
Public endpoint, no auth required — same access level as the REST tracking endpoints.

#### Subscribe — one bus's live location
```
/topic/ride/{rideId}
```
```json
{ "rideId": 5, "latitude": 26.494, "longitude": 89.368, "accuracy": 12.5, "timestamp": "2026-09-19T10:15:03Z" }
```
Published every time that ride's driver sends a GPS update. `accuracy` (metres) may be `null`; `timestamp` is an ISO-8601 instant (`Z`), so it reads the same in every time zone.

#### Subscribe — full active-bus list
```
/topic/activeRides
```
Same shape as `GET /api/ride/active/all`. Published whenever any ride starts or ends.

See [Live Updates](#-live-updates-websocket) for the full picture, including the fallback-polling behavior.

</details>

<details>
<summary><b>🗺️ Route APIs (public)</b></summary>

#### Get Route Stops Between Two Stops
```http
GET /api/routes?source=ALIPURDUAR&destination=FALAKATA&routeCode=APD_FLK
```
`routeCode` is optional — omitting it falls back to the original legacy route, unchanged from before multi-route support existed.

#### List All Routes (for the driver's route picker)
```http
GET /api/routes/list
```
Returns code, name, and stop count only — never the server file path.

#### Get Every Stop on One Route
```http
GET /api/routes/stops?routeCode=APD_FLK
```

#### Upcoming Scheduled Buses Between Two Stops
```http
GET /api/routes/upcoming?source=ALIPURDUAR&destination=FALAKATA&liveRoutes=APD_FLK
```
`liveRoutes` is optional: route codes that already have a live bus for this search, so those routes are not reported as *late*. See [Upcoming Scheduled Buses](#-upcoming-scheduled-buses).
```json
[ { "routeCode": "APD_FLK", "routeName": "Alipurduar ⇄ Falakata", "status": "DUE",
  "startStop": "Alipurduar", "departsStart": "11:00", "atSource": "11:00", "atDestination": "12:10",
  "minutesUntil": 5, "nextDay": false, "approximate": false, "stopsBetween": 4, "distanceKm": 35.0,
  "busNumbers": ["WB-23A-1245"] } ]
```
`status` is `DUE`, `UPCOMING` or `LATE`; times are `HH:mm`; at most 5 upcoming plus 3 late entries.

</details>

<details>
<summary><b>🏢 Admin Depot APIs</b></summary>

#### View Current Depot Codes
```http
GET /admin/depots
```

#### Upload New Depot Codes File
```http
POST /admin/depots/upload
Content-Type: multipart/form-data

file: depot-codes.xlsx
```
Replaces the entire depot list and reloads it immediately — no restart.

#### Download Example Template
```http
GET /admin/depots/template
```
Returns a ready-to-edit `.xlsx` with the correct headers and sample rows.

</details>

<details>
<summary><b>🛣️ Admin Route APIs</b></summary>

#### List All Routes (full detail)
```http
GET /admin/routes
```

#### Add a New Route
```http
POST /admin/routes/upload
Content-Type: multipart/form-data

routeCode: APD_FLK
routeName: Alipurduar ⇄ Falakata
file: route.xlsx
```
Fails if the route code already exists — use Update instead.

Optional extra fields (the admin form sends them):
```
sourceDepot / destinationDepot: where the route starts and ends (needed for the return route)
createReturn:     true (default) | false   — also create the return route B → A
returnRouteCode:  optional; blank = derived (APD_FLK → FLK_APD)
```
The response gains `returnRoute` (`created`, `routeCode`, `routeName`, `stopCount`, `message`) and, if it could not be made, `returnWarning`. The upload itself has succeeded either way. See [Return Routes](#-return-routes).

#### Update a Route (name and/or file)
```http
PUT /admin/routes/{routeCode}
Content-Type: multipart/form-data

routeName: Alipurduar ⇄ Falakata (revised)
file: (optional — omit to keep the existing stops)
```

#### Delete a Route
```http
DELETE /admin/routes/{routeCode}
```
Removes it from the cache, deletes the Excel file from disk, and removes the DB row.

#### Download Example Template
```http
GET /admin/routes/template
```

</details>

<details>
<summary><b>🔎 Admin Route Finder APIs</b></summary>

```http
GET /admin/route-finder/search?from=Alipurduar&to=Falakata     (either may be empty)
GET /admin/route-finder/{routeCode}/stops                      details + every stop + the return route, if any
PUT /admin/route-finder/{routeCode}/stops                      JSON, below
PUT /admin/route-finder/{routeCode}/details                    JSON, below
```
```json
// PUT .../stops
{ "alsoReturn": true,
  "stops": [ { "stopName": "Alipurduar", "latitude": 26.4799, "longitude": 89.5355,
    "distanceFromStartKm": 0, "slackTimeMin": 0 } ] }

// PUT .../details
{ "routeName": "Alipurduar ⇄ Falakata", "sourceDepot": "ALIPURDUAR", "destinationDepot": "FALAKATA",
  "busNumbers": ["WB-23A-1245"], "departureTimes": ["06:00", "09:30"] }
```
Search results carry `match` (`DIRECT`, `VIA`, `OPPOSITE`, `TOUCHES`), `fromStop` / `toStop`, `canEdit` and `ownerDepot`. Errors come back as `{ "error": "..." }`: `400` (invalid stops, with the stop number), `404`, `409` (a bus is running on the route). Admin login and the CSRF token are required. See [Route Finder](#-route-finder).

</details>

<details>
<summary><b>🏢 Depot APIs</b></summary>

All under `/depot/**`: depot login required, and the depot is always the logged-in one. `POST` / `PUT` / `DELETE` need the CSRF token.

#### Dashboard
```http
GET /depot/dashboard                          the page
GET /depot/api/buses                          { depot, buses: [ { busNumber, running, source, destination, stale, silentSeconds, ... } ] }
GET /depot/api/bus?number=WB%2023A%201245     one bus: current trip, last position, last 10 trips (404 if not this depot's)
```

#### Requests to the admin
```http
POST /depot/api/reports      { "type": "ROUTE_REQUEST", "busNumber": "", "place": "Alipurduar → Falakata", "description": "…" }
GET  /depot/api/reports      this depot's last 30 requests, with status and the admin's reply (never the internal note)
```
`type` is `ROUTE_REQUEST`, `ROUTE_CORRECTION`, `STOP_REQUEST`, `BUS_PROBLEM` or `OTHER`; description 10–1000 characters; max 10 per depot per hour (`429`).

#### The depot's routes
```http
GET    /depot/api/routes                        routes it can edit + routes ending at it (read-only)
GET    /depot/api/routes/template               the Excel template
GET    /depot/api/routes/{routeCode}/file       the stored stops sheet
POST   /depot/api/routes                        multipart: routeName, destinationDepot, file, busNumbers?, departureTimes?, createReturn? (default true)
PUT    /depot/api/routes/{routeCode}            multipart: routeName, destinationDepot?, busNumbers?, departureTimes?, file?
DELETE /depot/api/routes/{routeCode}            only routes the depot added
```
`404` for a route the depot may not see, `403` for one it may see but not change, `409` while a bus is running on it.

#### Route Finder (same shape as the admin's)
```http
GET /depot/api/route-finder/search?from=…&to=…
GET /depot/api/route-finder/{routeCode}/stops
PUT /depot/api/route-finder/{routeCode}/stops       { "alsoReturn": false, "stops": [ … ] }
PUT /depot/api/route-finder/{routeCode}/details     { "routeName": …, "destinationDepot": …, "busNumbers": […], "departureTimes": […] }
```
Any route can be read; changes need the edit rights in [Depot Dashboard](#-depot-dashboard) (`403` otherwise). `sourceDepot` in `details` is ignored for depots.

</details>

<details>
<summary><b>📢 Notice APIs</b></summary>

#### Live Notices (public, passenger banner)
```http
GET /api/notices/active
```
```json
[ { "id": 3, "title": "Route APD_FLK diverted", "message": "Via NH31 until 6 PM.", "severity": "WARNING",
  "routeCode": "APD_FLK", "busNumber": null, "createdAt": "2026-11-05T09:30:00" } ]
```
Only active, non-expired notices, most severe first.

#### Admin: list / publish / hide / delete
```http
GET    /admin/notices
POST   /admin/notices                       title, message, severity, routeCode?, busNumber?, expiresInHours?
PUT    /admin/notices/{id}/active?value=false
DELETE /admin/notices/{id}
```
Admin login required. `severity` is `INFO`, `WARNING` or `CRITICAL`; `expiresInHours` is 1 to 2160 (omit = never).

</details>

<details>
<summary><b>📥 Driver Report APIs</b></summary>

#### Driver: send a report
```http
POST /api/driver/reports
Content-Type: application/json
X-Driver-Token: a1b2c3d4-...

{ "type": "ROAD_BLOCKAGE", "place": "NH31 near Falakata", "description": "Bridge closed, trucks diverted." }
```
`type` is `BREAKDOWN`, `ROAD_BLOCKAGE`, `ROUTE_REQUEST` or `OTHER`.

| Status | Meaning |
|---|---|
| `200` | Saved |
| `400` | Bad type, or description not 5 to 1000 characters |
| `401` | Missing / expired driver token |
| `429` | More than 5 reports from this bus in the last hour |

#### Driver: my recent reports (status and admin reply)
```http
GET /api/driver/reports
X-Driver-Token: a1b2c3d4-...
```
Returns the bus's latest 20 reports with `status`, plus `adminReply` (the text the admin wrote for the driver, `null` if none) and `repliedAt` (ISO instant, `null` if none). The admin's internal note and a passenger's contact are never included.

```json
{ "id": 12, "type": "BREAKDOWN", "status": "NEED_INFO", "description": "Tyre burst near Falakata",
  "createdAt": "2026-11-14T10:00:00Z", "updatedAt": "2026-11-14T11:00:00Z",
  "adminReply": "Please send the exact stop name to your depot manager.", "repliedAt": "2026-11-14T11:00:00Z" }
```

#### Passenger: send a report
```http
POST /api/passenger/reports
Content-Type: application/json

{ "type": "LOCATION_WRONG", "busNumber": "WB-23A-1245", "place": "Alipurduar to Falakata",
  "description": "Map shows the bus at Sonapur but it is still at the depot.", "contact": "98xxxxxx12" }
```
`type` is `LOCATION_WRONG`, `BUS_NOT_RUNNING`, `CONDUCT`, `APP_PROBLEM` or `OTHER`. `busNumber`, `place` and `contact` are optional. A hidden `website` field must stay empty (anti-bot).

| Status | Meaning |
|---|---|
| `200` | Saved (also returned, without saving, if the honeypot was filled) |
| `400` | Bad type, bad bus number, or details not 5 to 1000 characters |
| `429` | Over the per-IP (3/h), per-bus (10/h) or overall (60/h) limit |

#### Admin: review
```http
GET    /admin/reports?status=NEW            (status optional)
PUT    /admin/reports/{id}                  status, adminNote?, adminReply?
POST   /admin/reports/{id}/publish          title, message, severity, expiresInHours?
DELETE /admin/reports/{id}
```
Admin login required. The list holds driver, passenger **and depot** reports (`source`; `contact` for passengers; `depotName` for depots). `status` is `NEW`, `UNDER_REVIEW`, `NEED_INFO`, `APPROVED` or `REJECTED`. Publishing creates a notice, sets the report to `APPROVED`, and returns `409` if it was already published. `adminReply` (max 500 characters) is the message the driver sees: leave the parameter out to keep the current reply, send it blank to remove it, send text to set it (only a real change updates `repliedAt`, so the driver is not told "new" again for an unchanged reply). It returns `400` when it is too long or the report came from a passenger.

</details>

---

## 🖥️ Frontend Pages

| Page | Who uses it | Description |
|---|---|---|
| `index.html` | Passenger | Notice banner at the top, then three search tabs — **Live Buses** (source → destination, custom autocomplete), **Depot Routes**, **Bus Number**; tap-anywhere bus cards, recent searches, quick results, an **Upcoming scheduled buses** box under the live results, a **Report a problem** footer link, header shortcuts to Driver/Admin |
| `track.html` | Passenger | Train-tracker style live timeline — arrival / departure per stop, per-stop ETA, bus on the rail, bottom status sheet, reload button, alarm, my-location panel, **Report a problem** (⋮ menu and ⚠️ chip), dark / light mode, see [The Tracking Page](#-the-tracking-page) |
| `driver.html` | Driver | Loading screen → bus number + depot + code login → straight into the live ride screen if that bus already has a running ride, otherwise the new-ride form → live ride screen with **Current stop position** card, **Live GPS / Simulate location** tabs and Stop Ride. The route picker is type-to-search, and a floating **Report an issue** button appears once logged in |
| `login.html` | Admin / Depot | Secure login form with an **Admin / Depot** switch (depot: pick the depot, enter its code) |
| `admin-buses.html` | Admin | Tabbed panel — **Active Buses** (live cards, search), **Depot Codes** (upload, template, current list), **Routes** (add with optional return route, update, delete, template, current list), **Route Finder** (search *From → To*, edit details and stops), **Schedule**, **Notices** (publish / hide / delete), **Reports** (driver, passenger and depot reports: review, status, notes, reply, publish as notice) |
| `/depot/dashboard` (`depot-dashboard.html`) | Depot staff | **Buses** (live cards, filters, tap for the bus map and trips), **Routes** (add / edit / delete the depot's own routes, with return route), **Find route** (search and edit), and a **Request / report** panel with the admin's replies |

---

## 🗂️ Project Structure
```
WIMB/
├── src/main/java/com/deep/WIMB/
│   ├── config/
│   │   ├── SecurityConfig.java          # Spring Security rules
│   │   ├── RedisConfig.java             # Redis template config
│   │   ├── WebSocketConfig.java         # STOMP/SockJS endpoint + broker config
│   │   ├── CorsConfig.java              # CORS from CORS_ALLOWED_ORIGINS (off by default) + /data/** mapping
│   │   └── StartupConfigValidator.java  # warns/refuses on a weak admin password
│   ├── controller/
│   │   ├── RideController.java
│   │   ├── LocationController.java
│   │   ├── RouteController.java         # public route lookup/list/stops
│   │   ├── DriverAuthController.java    # /api/driver/verify (also links the bus to its depot), /api/driver/depots
│   │   ├── AdminDepotController.java    # /admin/depots (view/upload/template)
│   │   ├── AdminRouteController.java    # /admin/routes (view/add/update/delete/template); an upload can also create the return route
│   │   ├── AdminRouteFinderController.java # /admin/route-finder (search, stops, update stops / details)
│   │   ├── DepotController.java         # /depot/dashboard, /depot/api/buses, /depot/api/bus
│   │   ├── DepotReportController.java   # /depot/api/reports (depot requests to the admin + replies)
│   │   ├── DepotRouteController.java    # /depot/api/routes (the depot's own routes)
│   │   ├── DepotRouteFinderController.java # /depot/api/route-finder
│   │   ├── NoticeController.java        # public GET /api/notices/active (passenger banner)
│   │   ├── AdminNoticeController.java   # /admin/notices (list/publish/hide/delete)
│   │   ├── DriverReportController.java  # /api/driver/reports (driver sends + sees own status and the admin's reply)
│   │   ├── PassengerReportController.java # /api/passenger/reports (public, rate-limited, honeypot)
│   │   ├── UpcomingBusController.java   # GET /api/routes/upcoming (scheduled buses coming soon)
│   │   ├── AdminReportController.java   # /admin/reports (review, status, note, publish as notice)
│   │   ├── DriverController.java        # serves the driver.html view (Thymeleaf)
│   │   ├── AdminController.java         # serves admin.html / admin-buses.html views
│   │   ├── HomeController.java
│   │   └── CsrfController.java
│   ├── service/
│   │   ├── RideService.java
│   │   ├── LocationService.java
│   │   ├── ActiveRideCache.java         # in-memory rideId→busNumber, avoids a DB hit per GPS ping
│   │   ├── BusNumbers.java              # bus-number normalisation shared by the passenger search
│   │   ├── BusSearchCache.java          # 5s TTL cache for bus-number search, cleared when a ride starts/ends
│   │   ├── UpcomingBusService.java      # next scheduled buses between two stops, from route departure times
│   │   ├── RedisLocationService.java    # Redis read/write/clear
│   │   ├── RouteExcelLoader.java        # loads/caches every registered route's Excel (path-normalized); parseBytes() checks a sheet without saving it
│   │   ├── DepotService.java            # depot buses, depot login names, links a bus to its depot
│   │   ├── DepotBusDetailService.java   # one bus's trip, last position and recent trips (own depot only)
│   │   ├── ReverseRouteLogic.java       # pure rules: return code / name, stops reversed + distances recalculated
│   │   ├── ReverseRouteService.java     # creates the return route B→A for an uploaded A→B
│   │   ├── RouteSheetWriter.java        # writes stops as the standard Excel route sheet
│   │   ├── RouteAccess.java             # who may edit / delete which route (admin vs depot)
│   │   ├── RouteFinderLogic.java        # pure rules: From→To matching, stop validation, bus / time cleaning
│   │   ├── RouteFinderService.java      # search + read + update stops / details for admin and depot
│   │   ├── DriverAccessService.java     # loads/reloads depot codes (DB-backed via AdminUpload), constant-time code check
│   │   ├── LoginRateLimiter.java        # failed-login counters per IP / depot / bus, lockouts
│   │   ├── RideActivityTracker.java     # when each ride last sent a location (drives stale/auto-end)
│   │   ├── RedisCircuitBreaker.java     # skips Redis for 30s after a failure
│   │   ├── LastLocationCache.java       # newest location per running ride, in memory
│   │   ├── LatestLocationResolver.java  # Redis / memory / database lookup of a bus's last location
│   │   ├── LocationRetentionService.java # deletes old GPS history in batches
│   │   ├── ClientIpResolver.java        # real client IP behind a proxy (spoof-safe X-Forwarded-For)
│   │   └── DriverTokenService.java      # issues/resolves driver tokens (Redis)
│   ├── exception/
│   │   ├── DriverNotVerifiedException.java
│   │   └── ApiExceptionHandler.java     # turns errors into JSON, not HTML pages
│   ├── scheduler/
│   │   └── LocationFlushScheduler.java  # batch flush Redis → PostgreSQL
│   │   ├── StaleRideScheduler.java      # auto-ends rides that stopped sending location
│   │   ├── LocationRetentionScheduler.java # nightly clean-up of old locations
│   ├── model/
│   │   ├── Ride.java
│   │   ├── Bus.java
│   │   ├── Route.java                   # routeCode, routeName, filePath, fileData (DB-backed), stopCount, ownerDepot (set when a depot added it)
│   │   ├── AdminUpload.java             # DB-backed store for depot codes / bus rosters / timetables
│   │   ├── Notice.java                  # passenger notice (severity, optional route/bus, expiry)
│   │   ├── DriverReport.java            # driver / passenger / depot report (source, contact, depotName) + status workflow + adminReply / repliedAt
│   │   └── Location.java               # implements Serializable; ride is @JsonIgnore (see Active Ride Cache)
│   ├── enums/
│   │   └── RideStatus.java
│   ├── repository/
│   │   ├── RideRepository.java          # incl. searchByBusNumber(...) — the bus-number search query
│   │   ├── BusRepository.java
│   │   ├── RouteRepository.java
│   │   ├── AdminUploadRepository.java
│   │   ├── NoticeRepository.java
│   │   └── DriverReportRepository.java
│   └── dto/
│       ├── StartRideRequest.java
│       ├── LocationUpdateRequest.java
│       ├── LocationBroadcast.java       # lean {rideId, lat, lng, accuracy, timestamp} payload for WebSocket pushes + last-loc
│       ├── ActiveRideResponse.java
│       ├── RouteStop.java
│       ├── UpcomingBus.java             # one scheduled bus suggestion (status, times, roster)
│       └── RouteSummary.java            # public-safe route listing (no file paths)
│
├── src/main/resources/
│   ├── templates/                       # Thymeleaf views
│   │   ├── driver.html
│   │   ├── admin.html
│   │   ├── admin-buses.html
│   │   └── depot-dashboard.html         # depot staff dashboard (Buses / Routes / Find route / Request)
│   ├── static/
│   │   ├── index.html                   # Passenger search, custom stop dropdown, clickable bus cards, once-per-session splash, Driver/Admin shortcuts
│   │   ├── track.html                   # Passenger tracking page: header, chips, arrival/departure timeline, bottom status sheet, themes
│   │   ├── login.html                   # Admin login
│   │   ├── js/
│   │   │   ├── index.js                 # autocomplete dropdown + search tabs (incl. bus-number search, caching, stale-result guard), tap-anywhere bus cards
│   │   │   ├── track.js                 # live timeline: WebSocket push + cached fallback poll, reconnect, tab wake-up, per-stop ETA, reload, alarm, recorded arrival/departure times
│   │   │   ├── driver.js                # login, auto-resume, GPS sending (no dropped fixes), Simulate location (follows the ride's direction), current-stop card, tracking health
│   │   │   ├── native-gps.js            # GPS source: browser, or background service inside the Android app
│   │   │   ├── geo-utils.js             # passenger location helpers: nearest stop, distances, error messages
│   │   │   ├── notices.js               # passenger notice banner (polls /api/notices/active)
│   │   │   ├── admin-notices.js         # admin Notices tab
│   │   │   ├── driver-reports.js        # driver Report an issue button, form, status list + admin replies + unread badge
│   │   │   ├── passenger-reports.js     # passenger Report a problem bottom sheet (home + tracking page)
│   │   │   ├── upcoming-buses.js        # "Upcoming scheduled buses" box under the live search results
│   │   │   ├── admin-reports.js         # admin Reports tab (driver, passenger and depot reports, reply)
│   │   │   ├── route-finder.js          # Route Finder UI shared by the admin and depot pages (search, stop editor, route sketch)
│   │   │   ├── searchable-select.js     # type-to-search <select> (driver route picker)
│   │   │   └── admin-buses.js
│   │   ├── images/
│   │   │   └── logo.png                 # the project logo (used instead of the old bus emoji)
│   │   └── data/
│   │       └── stops.json               # auto-generated from the legacy route's Excel
│   ├── routes/
│   │   └── route_APD_FLK.xlsx           # legacy route master data (build-time)
│   └── application.properties           # reads all secrets from environment variables
│
├── data/
│   ├── depot-codes.xlsx                 # depot codes (runtime, admin-uploaded; seeded into the Docker image)
│   └── routes/                          # every admin-added route's Excel file
│       └── APD_FLK.xlsx
│
├── driver-app/                          # Android wrapper (Capacitor) for background GPS
├── tests/js/                            # browser-script tests (Node, no dependencies)
├── src/test/java/                       # Java unit tests (run by ./mvnw test)
├── src/test-extra/                      # opt-in H2 / security / Mockito tests (-Pextra-tests)
├── .github/workflows/tests.yml          # CI: runs the tests on every push
├── Dockerfile                           # multi-stage build: Maven build → slim JRE runtime
└── pom.xml
```

---

## ⚙️ Setup & Run

### Prerequisites

- Java 21+
- A PostgreSQL database (Neon or any Postgres instance)
- Maven 3.8+
- A Redis instance (Upstash or any Redis-compatible instance)

### Steps
```bash
# 1. Clone the repository
git clone https://github.com/Deep-Saha1925/Where-is-my-Bus.git
cd Where-is-my-Bus
```
```bash
# 2. Set environment variables for local development
```
`application.properties` reads everything from environment variables — nothing sensitive is hardcoded or committed:
```properties
# Database (PostgreSQL — e.g. a free Neon project)
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update

# Redis (e.g. a free Upstash database)
spring.data.redis.host=${REDIS_HOST}
spring.data.redis.port=${REDIS_PORT:6379}
spring.data.redis.password=${REDIS_PASSWORD}
spring.data.redis.ssl.enabled=true

# Admin credentials
wimb.admin.username=${ADMIN_USERNAME}
wimb.admin.password=${ADMIN_PASSWORD}

# Depot codes file (created/updated via the admin panel — no need to
# create it manually; the app just waits for the first upload)
wimb.depot.file.path=data/depot-codes.xlsx

# Directory admin-added routes are stored in (same idea — created automatically)
wimb.route.dir=data/routes
```
Set the actual values as real environment variables. The easiest way locally:

1. Copy `.env.example` to `.env` (already git-ignored) and fill in real values.
2. Load it in your IDE's run configuration (IntelliJ: EnvFile plugin or built-in env-file support), or export the variables in your shell.
3. In production (Render) set the same names in the dashboard under *Environment*.

| Variable | Purpose |
|---|---|
| `ADMIN_USERNAME` / `ADMIN_PASSWORD` | Admin login. Use a long random password (12+ chars). |
| `DB_URL` / `DB_USERNAME` / `DB_PASSWORD` | PostgreSQL (e.g. Neon). |
| `REDIS_HOST` / `REDIS_PORT` / `REDIS_PASSWORD` | Redis (e.g. Upstash). |
| `ENFORCE_STRONG_ADMIN_PASSWORD` | Optional. `true` = refuse to start with a weak/blank admin password (recommended in production). Default `false` = warning only. |

> 🔒 **Never commit real credentials**: not in `application.properties`, not in any file tracked by git. `.gitignore` blocks `.env`, `.env.*`, `env.*`, key files and `data/depot-codes.xlsx` (depot codes are driver credentials and live in the database, uploaded through the admin panel). Only `.env.example`, which has placeholders only, is committed. `.dockerignore` keeps the same files out of Docker images. If a secret ever lands in git, follow [`SECURITY-CLEANUP.md`](SECURITY-CLEANUP.md): rotate first, then purge history.

```bash
# 3. Build and run
./mvnw spring-boot:run
```
```bash
# 4. Open in browser
open http://localhost:8080             # Passenger view
open http://localhost:8080/driver.html # Driver panel
open http://localhost:8080/login.html  # Admin or Depot login (switch the role on the form)
open http://localhost:8080/depot/dashboard # Depot dashboard (after signing in as a depot)
```
```bash
# 5. First-time setup
# Log in as admin →
#   Depot Codes tab: download the example template, fill in real depots, upload.
#   Routes tab: download the example template, fill in a real route, upload.
# Drivers can verify and start rides immediately after — no restart required.
# Depot staff: Login page → switch to Depot → pick the depot → enter its depot code.
#   Their buses appear on the dashboard as soon as a driver signs in with that depot's code.
```

### Verify Redis is working
```bash
# After starting a ride, check Redis (via redis-cli pointed at your Upstash instance,
# or the Upstash web console's Data Browser)
KEYS *                          # should show location:ride:1 and driver:token:* entries
LLEN location:ride:1            # number of buffered locations
LRANGE location:ride:1 0 -1     # all buffered location JSON
TTL driver:token:<uuid>         # seconds remaining before that driver's token expires
```

---

## 🚀 Deployment

WIMB is deployed on **[Render](https://render.com)** using **Docker**, since Render has no native Java runtime — the `Dockerfile` at the project root handles the build.

### How it's built
A multi-stage `Dockerfile`:
1. **Build stage** — `eclipse-temurin:21-jdk`, runs `./mvnw clean package` to produce the jar
2. **Runtime stage** — `eclipse-temurin:21-jre` (slim), copies in the built jar plus the seed `data/` folder (depot codes + route Excel files needed at startup), and runs `java -jar app.jar`

### Environment variables (set on the host, never in the repo)

| Variable | Purpose |
|---|---|
| `PORT` | Set automatically by Render — the app binds to it via `server.port=${PORT:8080}` |
| `ADMIN_USERNAME`, `ADMIN_PASSWORD` | Admin login credentials |
| `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` | Neon Postgres connection |
| `REDIS_HOST`, `REDIS_PORT`, `REDIS_PASSWORD` | Upstash Redis connection |
| `ENFORCE_STRONG_ADMIN_PASSWORD` | `true` = refuse to start with a weak admin password (recommended) |
| `TRUSTED_PROXY_HOPS` | Trusted proxies in front of the app, used to find the real client IP for rate limiting (Render = `1`, default) |
| `CORS_ALLOWED_ORIGINS` | Leave **unset** in production; dev-only list of extra allowed origins |
| `REDIS_CIRCUIT_COOLDOWN_SECONDS` (optional) | How long to skip Redis after a failure, see [When Redis Is Down](#-when-redis-is-down) |
| `LOCATION_RETENTION_DAYS`, `RETENTION_*` (optional) | Location clean-up, see [Location Clean-up](#-location-history-clean-up) |
| `RIDE_STALE_AFTER_SECONDS`, `RIDE_AUTO_END_AFTER_SECONDS`, `RIDE_CLEANUP_INTERVAL_MS` (optional) | Ghost-ride timing, see [Ghost Rides](#-ghost-rides-auto-end) |
| `LOGIN_*` (optional) | Tune the driver-login rate limits, see [Login Rate Limiting & CORS](#-login-rate-limiting--cors) |

### Deploying your own instance

1. Fork/clone the repo and push it to your own GitHub account
2. On Render: **New → Web Service**, connect the repo, set **Runtime → Docker** (Render auto-detects the `Dockerfile`)
3. Add the environment variables above under the service's **Environment** tab, using your own Neon/Upstash credentials
4. Deploy — Render builds the image and gives you a public HTTPS URL
5. Log in as admin and upload your real depot codes + at least one route (see [Setup & Run](#-setup--run) step 5)

### Notes on the free tier
- **Cold starts** — the service sleeps after ~15 minutes idle; the first request after a gap takes 30–50s to wake up
- **Route & admin-upload files are DB-backed, not disk-backed** — route Excel files (`Route.fileData`) and other admin uploads (depot codes, bus rosters, timetables — via `AdminUpload`) are stored as `bytea` in Postgres and loaded from there, so they survive redeploys and restarts without needing anything baked into the Docker image. A copy is still written to the container's local disk on upload, but that's a best-effort debugging convenience only — the app never reads from it, so a wiped ephemeral filesystem (Render's free-tier default behavior) doesn't lose any data.

---

## 🚀 Future Enhancements

- [x] ~~WebSocket live tracking (replace 3s polling)~~ — done: STOMP over SockJS, see [Live Updates](#-live-updates-websocket)
- [x] ~~Admin Excel upload panel (no restart needed)~~ — done, for depot codes **and** routes
- [x] ~~Multi-route support per Excel file~~ — done: admin can add/update/delete routes, driver picks one explicitly
- [x] ~~Deploy to production~~ — done: Docker + Render, live at the link above
- [x] ~~Move admin-uploaded files (routes, depot codes) off the container's ephemeral disk and into the database~~ — done: both are `bytea` columns in Postgres now, disk copies are best-effort only
- [x] ~~Give `Ride` a real route reference, so `track.html` resolves correctly for any route~~ — done: `Ride.routeCode`
- [x] ~~Passenger search by bus number~~ — done: DB-backed query + short caches, see [Search by Bus Number](#-search-by-bus-number)
- [x] ~~Driver-side testing without a real bus~~ — done: Simulate location tab
- [x] ~~Passenger "use my location"~~ — done: nearest stop on the home page, distance to the bus on the tracking page
- [x] ~~Buses disappearing from search when Redis is down~~ — done: circuit breaker, in-memory last location, database fallback, tokens in memory
- [x] ~~Location history growing forever~~ — done: nightly clean-up of rows older than 30 days
- [x] ~~Passenger notices for route / bus problems~~ — done: admin-posted banner on the home page, see [Notices & Driver Reports](#-notices--driver-reports)
- [x] ~~Drivers reporting issues to the admin~~ — done: report form, status workflow, publish as notice
- [x] ~~Drivers could only scroll to find a route~~ — done: type-to-search route picker
- [x] ~~"Not available" dead end when a bus is about to leave~~ — done: upcoming scheduled buses (due soon, later, late / not live yet), see [Upcoming Scheduled Buses](#-upcoming-scheduled-buses)
- [x] ~~Passengers could not report problems~~ — done: public report sheet, same admin inbox as driver reports
- [x] ~~Bus running but not shown on its depot's dashboard~~ — done: a bus is attached to the depot when its driver signs in with that depot's code
- [x] ~~Depot staff dashboard~~ — done: live buses, filters, tap a bus for its map and trips, see [Depot Dashboard](#-depot-dashboard)
- [x] ~~Depots asking the admin for routes / stops by phone~~ — done: request panel, same Reports inbox, replies come back to the depot
- [x] ~~Depots waiting for the admin to add every route~~ — done: depots add and manage their own routes, with ownership rules, validation and an audit trail
- [x] ~~Second Excel file for every B → A route~~ — done: the return route is generated automatically, see [Return Routes](#-return-routes)
- [x] ~~Finding and fixing the route between two places~~ — done: Route Finder for admin and depot with a stop editor, see [Route Finder](#-route-finder)
- [x] ~~Bus emoji in the UI~~ — done: the project logo is used everywhere it can be (not in plain-text share messages)
- [ ] Regenerate the return route when a route's **whole file** is replaced from the Routes tab (the Route Finder already offers it for stop edits)
- [ ] Optional admin approval before a depot-added route goes live (today it is live at once and the admin is notified in Reports)
- [ ] Hidden waypoints for road bends: a bus on a road that curves more than about 1.5 km away from the straight line between two far-apart stops is treated as off route until more stops are added
- [ ] Tie a bus number to each departure time (so the box can say *"BUS1 at 11:00"*, not just the route)
- [ ] A real per-stop timetable instead of estimating the time at middle stops
- [x] ~~Show the admin's reply (not just the status) to the driver in the driver app~~ — done: separate `adminReply` text, green reply box with a NEW tag and an unread count on the Report button, see [Notices & Driver Reports](#-notices--driver-reports)
- [ ] Edit a notice after publishing it; type-to-search on the driver's Start / Destination stop pickers
- [ ] Optional photo on a driver report
- [ ] Push the notice banner over WebSocket instead of polling every 60 seconds
- [ ] Database migrations (Flyway) instead of `ddl-auto=update` — postponed on purpose
- [x] ~~Driver GPS dying when the phone locks~~ — done in code: background-GPS Android app scaffold + honest tracking status (app build still to be tested)
- [x] ~~Tracking page redesign~~ — done: train-tracker style layout, arrival / departure per stop, per-stop ETA from real speed, reload button with short-lived cache, alarm, light / dark themes
- [x] ~~Driver simulator running the wrong way when the Excel sheet lists a route in reverse~~ — done: always follows the ride's own direction
- [x] ~~Extra "resume or start new" page for drivers~~ — removed: a bus runs one route, so a running ride is reopened directly
- [ ] Show arrival / departure times for stops passed **before** a passenger opened the page (needs the server to return the ride's location history)
- [x] ~~Real automated tests~~ — done: Java + browser-script unit tests, opt-in integration tests, CI
- [x] ~~Ghost buses (rides left ACTIVE forever)~~ — done: hidden after 5 min, auto-ended after 30 min of silence
- [x] ~~Brute-force protection for the driver login~~ — done: per-IP / per-depot / per-bus lockouts (HTTP 429)
- [x] ~~Hard-coded CORS origins~~ — done: configurable, off by default
- [ ] Move the login rate-limit counters to Redis when running multiple instances
- [ ] Move `BusSearchCache` to Redis too when running multiple instances (same caveat as `ActiveRideCache`)
- [ ] Move `ActiveRideCache` and the WebSocket message broker from in-memory to Redis-backed, once the app runs more than one instance (see the caveats in [Active Ride Cache](#-active-ride-cache) and [Live Updates](#-live-updates-websocket))
- [ ] Push notifications when bus is nearby (the in-page ⏰ Alarm works while the tracking page stays open; real background push is still to do)
- [ ] Per-bus (not just per-depot) driver codes, for finer-grained access control
- [ ] Passenger seat booking
- [ ] Analytics dashboard for operators
- [ ] Mobile app (Android)

---

## 📜 License

**Copyright © 2025–2026 Deep Saha. All rights reserved.**

This is **proprietary software**, not open source. Seeing the code on GitHub does **not** give you permission to use it. Without the owner's written permission you may not copy, modify, host, run, redistribute, sell, or build on it, use it commercially, use the name *Where Is My Bus* / *WIMB* for your own product, or present any part of it as your own work. Reading the source for personal, non-commercial learning is allowed.

- Full terms: [LICENSE](LICENSE)
- Open-source libraries used (they keep their own licenses): [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md)
- Want to use, license, or collaborate on this project? Contact the author via [GitHub](https://github.com/Deep-Saha1925) and ask for written permission.
---
## 👨‍💻 Author

<div align="center">

**Deep Saha**

*Backend & System Design Enthusiast*

Java · Spring Boot · Real-Time Systems · North Bengal

[![GitHub](https://img.shields.io/badge/GitHub-Deep--Saha1925-181717?style=for-the-badge&logo=github)](https://github.com/Deep-Saha1925)

---

*Built with ❤️ for North Bengal*

</div>