package com.nhnacademy.aiflyschedule.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 전체 항공사 목록
 * @param airlineId
 * @param airlineName
 */
public record AirlineInfoResponse(
        @JsonProperty("airlineId") String airlineId,
        @JsonProperty("airlineNm") String airlineName
) {
}
