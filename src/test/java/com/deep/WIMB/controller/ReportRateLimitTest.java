/*
 * Where Is My Bus (WIMB)
 * Copyright (c) 2025-2026 Deep Saha. All rights reserved.
 * Proprietary and confidential. See the LICENSE file in the project root.
 * Unauthorized copying, modification, distribution, hosting or use is prohibited.
 */
package com.deep.WIMB.controller;

import com.deep.WIMB.TestFields;
import com.deep.WIMB.model.DriverReport;
import com.deep.WIMB.repository.DriverReportRepository;
import com.deep.WIMB.service.ClientIpResolver;
import com.deep.WIMB.service.DepotService;
import com.deep.WIMB.service.DriverTokenService;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import java.lang.reflect.Proxy;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicLong;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** The report limits for passengers, drivers and depots, including a burst of parallel requests. */
class ReportRateLimitTest {

    /** In-memory stand-in for the repository. save() is slow on purpose, so a missing lock would show up. */
    private final List<DriverReport> rows = Collections.synchronizedList(new ArrayList<>());
    private final AtomicLong ids = new AtomicLong();
    private DriverReportRepository repo;

    @BeforeEach
    void setUp() {
        repo = (DriverReportRepository) Proxy.newProxyInstance(
                DriverReportRepository.class.getClassLoader(),
                new Class<?>[]{DriverReportRepository.class},
                (proxy, m, a) -> {
                    switch (m.getName()) {
                        case "save": {
                            Thread.sleep(5);
                            DriverReport r = (DriverReport) a[0];
                            r.setId(ids.incrementAndGet());
                            rows.add(r);
                            return r;
                        }
                        case "countDriverReportsSince":
                            return count(r -> r.getBusNumber().equals(a[0])
                                    && (r.getSource() == null || DriverReport.SOURCE_DRIVER.equals(r.getSource())),
                                    (LocalDateTime) a[1]);
                        case "countBySourceAndCreatedAtAfter":
                            return count(r -> a[0].equals(r.getSource()), (LocalDateTime) a[1]);
                        case "countBySourceAndBusNumberAndCreatedAtAfter":
                            return count(r -> a[0].equals(r.getSource()) && a[1].equals(r.getBusNumber()),
                                    (LocalDateTime) a[2]);
                        case "countByDepotNameAndSourceAndCreatedAtAfter":
                            return count(r -> a[0].equals(r.getDepotName()) && a[1].equals(r.getSource()),
                                    (LocalDateTime) a[2]);
                        case "toString": return "fake repository";
                        default: throw new UnsupportedOperationException(m.getName());
                    }
                });
    }

    private long count(java.util.function.Predicate<DriverReport> match, LocalDateTime after) {
        synchronized (rows) {
            return rows.stream().filter(match).filter(r -> r.getCreatedAt().isAfter(after)).count();
        }
    }

    /** Moves every stored report back in time, as if that long had passed. */
    private void ageRows(long hours) {
        synchronized (rows) {
            rows.forEach(r -> r.setCreatedAt(r.getCreatedAt().minusHours(hours)));
        }
    }

    private static int status(ResponseEntity<?> r) { return r.getStatusCode().value(); }

    private static HttpServletRequest from(String ip) {
        return (HttpServletRequest) Proxy.newProxyInstance(
                HttpServletRequest.class.getClassLoader(),
                new Class<?>[]{HttpServletRequest.class},
                (proxy, m, a) -> {
                    switch (m.getName()) {
                        case "getRemoteAddr": return ip;
                        case "getHeader": return null;
                        default: throw new UnsupportedOperationException(m.getName());
                    }
                });
    }

    private static <T> List<T> inParallel(int n, Callable<T> task) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(n);
        CountDownLatch go = new CountDownLatch(1);
        List<Future<T>> futures = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            futures.add(pool.submit(() -> { go.await(); return task.call(); }));
        }
        go.countDown();
        List<T> out = new ArrayList<>();
        for (Future<T> f : futures) out.add(f.get());
        pool.shutdown();
        return out;
    }

    // ---------- driver ----------

    private DriverReportController driverController() {
        DriverTokenService tokens = new DriverTokenService() {
            @Override public String resolveBusNumber(String token) { return "WB-1"; }
        };
        return new DriverReportController(repo, tokens);
    }

    private ResponseEntity<?> driverSend(DriverReportController c) {
        return c.create(new DriverReportController.CreateRequest("BREAKDOWN", "x", "Engine trouble"), "t");
    }

    @Test
    void driverIsLimitedPerHourAndPerDay() {
        DriverReportController c = driverController();
        for (int i = 0; i < 5; i++) assertEquals(200, status(driverSend(c)));
        assertEquals(429, status(driverSend(c)));       // 6th inside an hour

        // spread over the day: 5 per hour is fine until the 20 per day cap
        for (int round = 1; round < 4; round++) {
            ageRows(2);
            for (int i = 0; i < 5; i++) assertEquals(200, status(driverSend(c)));
        }
        ageRows(2);
        assertEquals(429, status(driverSend(c)));       // 20 in the last 24 hours
        ageRows(20);
        assertEquals(200, status(driverSend(c)));       // the day window has moved on
    }

    @Test
    void parallelDriverRequestsCannotBeatTheHourlyLimit() throws Exception {
        DriverReportController c = driverController();
        List<Integer> codes = inParallel(30, () -> status(driverSend(c)));
        assertEquals(5, codes.stream().filter(s -> s == 200).count());
        assertEquals(5, rows.size());
    }

    // ---------- depot ----------

    private ResponseEntity<?> depotSend(DepotReportController c) {
        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(DepotService.LOGIN_PREFIX + "ALIPURDUAR", null);
        return c.create(new DepotReportController.CreateRequest("OTHER", null, "Somewhere", "A long enough description"), auth);
    }

    @Test
    void depotIsLimitedPerHourAndPerDay() {
        DepotReportController c = new DepotReportController(repo, null, null);
        for (int i = 0; i < 10; i++) assertEquals(200, status(depotSend(c)));
        assertEquals(429, status(depotSend(c)));        // 11th inside an hour

        for (int round = 1; round < 4; round++) {
            ageRows(2);
            for (int i = 0; i < 10; i++) assertEquals(200, status(depotSend(c)));
        }
        ageRows(2);
        assertEquals(429, status(depotSend(c)));        // 40 in the last 24 hours
    }

    @Test
    void parallelDepotRequestsCannotBeatTheHourlyLimit() throws Exception {
        DepotReportController c = new DepotReportController(repo, null, null);
        List<Integer> codes = inParallel(40, () -> status(depotSend(c)));
        assertEquals(10, codes.stream().filter(s -> s == 200).count());
        assertEquals(10, rows.size());
    }

    // ---------- passenger ----------

    private PassengerReportController passengerController() {
        ClientIpResolver resolver = new ClientIpResolver();
        TestFields.set(resolver, "trustedHops", 1);
        return new PassengerReportController(repo, resolver);
    }

    private ResponseEntity<?> passengerSend(PassengerReportController c, String ip, String bus) {
        return c.create(new PassengerReportController.CreateRequest(
                "CONDUCT", bus, "Stop", "Conductor was rude", null, null), from(ip));
    }

    @Test
    void passengerIsLimitedPerIpPerHourAndPerDay() {
        PassengerReportController c = passengerController();
        for (int i = 0; i < 3; i++) assertEquals(200, status(passengerSend(c, "8.8.8.8", "")));
        assertEquals(429, status(passengerSend(c, "8.8.8.8", "")));       // 4th inside an hour
        assertEquals(200, status(passengerSend(c, "9.9.9.9", "")));       // another IP is unaffected

        // the same IP, 3 an hour for several hours: stops at 10 for the day
        PassengerReportController d = passengerController();
        long hourMs = 3_600_000L;
        java.util.concurrent.atomic.AtomicInteger ok = new java.util.concurrent.atomic.AtomicInteger();
        for (int hour = 0; hour < 6; hour++) {
            for (int i = 0; i < 3; i++) if (status(passengerSend(d, "7.7.7.7", "")) == 200) ok.incrementAndGet();
            shiftIpHistory(d, hourMs);                                     // pretend an hour went by
        }
        assertEquals(10, ok.get());
    }

    @SuppressWarnings("unchecked")
    private static void shiftIpHistory(PassengerReportController c, long ms) {
        try {
            java.lang.reflect.Field f = PassengerReportController.class.getDeclaredField("hitsByIp");
            f.setAccessible(true);
            for (java.util.Deque<Long> q : ((java.util.Map<String, java.util.Deque<Long>>) f.get(c)).values()) {
                synchronized (q) {
                    List<Long> moved = new ArrayList<>();
                    for (Long t : q) moved.add(t - ms);
                    q.clear();
                    q.addAll(moved);
                }
            }
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }

    @Test
    void passengerPerBusLimitHoldsUnderParallelRequests() throws Exception {
        PassengerReportController c = passengerController();
        // 30 different IPs, so only the per-bus limit (10 an hour) can stop them
        java.util.concurrent.atomic.AtomicInteger n = new java.util.concurrent.atomic.AtomicInteger();
        List<Integer> codes = inParallel(30, () -> status(passengerSend(c, "20.1.1." + n.incrementAndGet(), "WB-9")));
        assertEquals(10, codes.stream().filter(s -> s == 200).count());
        assertEquals(10, rows.size());
    }
}
