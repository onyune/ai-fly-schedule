package com.nhnacademy.aiflyschedule.controller;


import com.nhnacademy.aiflyschedule.tool.AirlineInfoTool;
import com.nhnacademy.aiflyschedule.tool.AirportInfoTool;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/info")
public class InfoToolController {

    private final AirportInfoTool airportTool;
    private final AirlineInfoTool airlineTool;

    public InfoToolController(AirportInfoTool airportTool, AirlineInfoTool airlineTool) {
        this.airportTool = airportTool;
        this.airlineTool = airlineTool;
    }

    /**
     * 공항 목록 조회
     * GET /api/info/airports
     */
    @GetMapping("/airports")
    public String getAirports() {
        var airports = airportTool.getAirportList();

        StringBuilder sb = new StringBuilder();
        sb.append("전국 공항 목록:\n\n");

        airports.forEach(airport -> {
            sb.append(String.format("- %s (%s) \n",
                    airport.airportName(),
                    airport.airportId()
                    ));
        });

        return sb.toString();
    }

    /**
     * 항공사 목록 조회
     * GET /api/info/airlines
     */
    @GetMapping("/airlines")
    public String getAirlines() {
        var airlines = airlineTool.getAirlineList();

        StringBuilder sb = new StringBuilder();
        sb.append("국내 항공사 목록:\n\n");

        airlines.forEach(airline -> {
            sb.append(String.format("- %s (%s) \n",
                    airline.airlineName(),
                    airline.airlineId()));
        });

        return sb.toString();
    }

    /**
     * 공항 코드 조회
     * GET /api/info/airport-code?name=광주
     */
    @GetMapping("/airport-code")
    public String getAirportCode(@RequestParam String name) {
        return "공항 코드: " + airportTool.getAirportCode(name);
    }

    /**
     * 항공사 ID 조회
     * GET /api/info/airline-id?name=아시아나항공
     */
    @GetMapping("/airline-id")
    public String getAirlineId(@RequestParam String name) {
        return "항공사 ID: " + airlineTool.getAirlineId(name);
    }
}