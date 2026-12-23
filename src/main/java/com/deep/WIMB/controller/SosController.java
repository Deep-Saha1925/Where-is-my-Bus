package com.deep.WIMB.controller;

import com.deep.WIMB.enums.RideStatus;
import com.deep.WIMB.model.DriverReport;
import com.deep.WIMB.model.Location;
import com.deep.WIMB.model.Ride;
import com.deep.WIMB.repository.DriverReportRepository;
import com.deep.WIMB.repository.RideRepository;
import com.deep.WIMB.service.ClientIpResolver;
import com.deep.WIMB.service.LatestLocationResolver;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/** Passenger SOS. Public like the other /api/passenger/** endpoints; stored as a report of type SOS. */
@RestController
@RequestMapping("/api/passenger/sos")
@RequiredArgsConstructor
public class SosController {

    private static final long WINDOW_MS = 600_000L;
    private static final int MAX_PER_IP = 3;

    private final DriverReportRepository reports;
    private final RideRepository rides;
    private final LatestLocationResolver locations;
    private final ClientIpResolver ipResolver;
    private final Map<String, Deque<Long>> hits = new ConcurrentHashMap<>();

    public record SosRequest(Long rideId, Double latitude, Double longitude) {}

    @PostMapping
    public ResponseEntity<?> raise(@RequestBody SosRequest req, HttpServletRequest http) {
        // Only a running ride counts; bus number and bus position come from the server, not the caller.
        Ride ride = req.rideId() == null ? null : rides.findById(req.rideId()).orElse(null);
        if (ride == null || ride.getStatus() != RideStatus.ACTIVE) {
            return ResponseEntity.badRequest().body(Map.of("error", "This bus is not running. Call 112."));
        }
        if (limited(ipResolver.resolve(http))) {
            return ResponseEntity.status(429).body(Map.of("error", "Alert limit reached. Call 112."));
        }

        Location bus = locations.find(ride.getId());
        String busPos = bus == null ? "unknown" : point(bus.getLatitude(), bus.getLongitude())
                + " (recorded " + DriverReport.toInstant(bus.getTimestamp()) + ")";
        Double lat = req.latitude(), lon = req.longitude();
        boolean hasMine = lat != null && lon != null && Math.abs(lat) <= 90 && Math.abs(lon) <= 180;

        LocalDateTime now = LocalDateTime.now();
        DriverReport r = new DriverReport();
        r.setSource(DriverReport.SOURCE_PASSENGER);
        r.setType("SOS");
        r.setBusNumber(ride.getBus().getBusNumber());
        r.setDescription("PASSENGER SOS\nBus position: " + busPos
                + "\nPassenger position: " + (hasMine ? point(lat, lon) : "not shared"));
        r.setStatus(DriverReport.NEW);
        r.setCreatedAt(now);
        r.setUpdatedAt(now);
        reports.save(r);
        return ResponseEntity.ok(Map.of("id", r.getId()));
    }

    private static String point(double lat, double lon) {
        return lat + ", " + lon + " https://maps.google.com/?q=" + lat + "," + lon;
    }

    private boolean limited(String ip) {
        long now = System.currentTimeMillis();
        if (hits.size() > 10_000) hits.clear();
        Deque<Long> q = hits.computeIfAbsent(String.valueOf(ip), k -> new ArrayDeque<>());
        synchronized (q) {
            while (!q.isEmpty() && now - q.peekFirst() > WINDOW_MS) q.pollFirst();
            if (q.size() >= MAX_PER_IP) return true;
            q.addLast(now);
            return false;
        }
    }
}
