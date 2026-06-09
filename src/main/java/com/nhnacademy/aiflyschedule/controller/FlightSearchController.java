package com.nhnacademy.aiflyschedule.controller;

import com.nhnacademy.aiflyschedule.tool.FlightSearchTool;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/flight")
public class FlightSearchController {

    private final FlightSearchTool flightSearchTool;

    public FlightSearchController(FlightSearchTool flightSearchTool) {
        this.flightSearchTool = flightSearchTool;
    }

    /**
     * 항공편 검색 테스트
     * GET /api/flight/search?departure=광주&arrival=제주&date=내일
     */
    @GetMapping("/search")
    public String searchFlights(
            @RequestParam String departure,
            @RequestParam String arrival,
            @RequestParam String date) {

        var result = flightSearchTool.searchFlightsByAirline(departure, arrival, date);

        StringBuilder sb = new StringBuilder();
        sb.append("항공편 검색 결과:\n\n");

        result.forEach((airline, flights) -> {
            sb.append("[").append(airline).append("]\n");
            flights.forEach(flight -> {
                sb.append("  - ").append(flight.getFlightId())
                  .append(" (").append(flight.getDepartureTime())
                  .append(" → ").append(flight.getArrivalTime())
                  .append(") ").append(flight.getEconomyCharge()).append("원\n");
            });
            sb.append("\n");
        });

        return sb.toString();
    }
}