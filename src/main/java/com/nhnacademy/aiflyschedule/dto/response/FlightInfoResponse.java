package com.nhnacademy.aiflyschedule.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FlightInfoResponse {

    @JsonProperty("vihicleId")
    private String flightId; // 편명 (예: OZ8141)

    @JsonProperty("airlineNm")
    private String airlineName;      // 항공사명 (예: 아시아나항공)

    @JsonProperty("depPlandTime")
    private String departureTime;    // 출발 시간 YYYYMMDDHHMI

    @JsonProperty("arrPlandTime")
    private String arrivalTime;      // 도착 시간

    @JsonProperty("economyCharge")
    private Integer economyCharge;   // Economy 요금 (일반석 운임)

    @JsonProperty("prestigeCharge")
    private Integer prestigeCharge;   // 비즈니스석 요금

    @JsonProperty("depAirportNm")
    private String departureAirport; // 출발 공항명

    @JsonProperty("arrAirportNm")
    private String arrivalAirport;   // 도착 공항명
}
