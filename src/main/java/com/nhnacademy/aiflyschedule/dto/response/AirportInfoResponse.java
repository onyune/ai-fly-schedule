package com.nhnacademy.aiflyschedule.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 전체 공항 목록
 * @param airportId
 * @param airportName
 */
public record AirportInfoResponse (
        @JsonProperty("airportId") String airportId,
        @JsonProperty("airportNm") String airportName
){
}
