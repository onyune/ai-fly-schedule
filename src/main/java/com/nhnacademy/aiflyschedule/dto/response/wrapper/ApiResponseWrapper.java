package com.nhnacademy.aiflyschedule.dto.response.wrapper;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.nhnacademy.aiflyschedule.dto.response.ApiResponseHeader;
import com.nhnacademy.aiflyschedule.dto.response.FlightInfoResponse;
import java.util.List;
import lombok.Data;

@Data
public class ApiResponseWrapper {

    @JsonProperty("response")
    private ApiResponse response;

    @Data
    public static class ApiResponse{
        @JsonProperty("header")
        private ApiResponseHeader header;

        @JsonProperty("body")
        private ResponseBody body;
    }

    @Data
    public static class ResponseBody{
        @JsonProperty("items")
        private Items items;

        @JsonProperty("numOfRows")
        private Integer numOfRows; //한 페이지 결과 수

        @JsonProperty("pageNo")
        private Integer pageNo; // 페이지 수

        @JsonProperty("totalCount")
        private Integer totalCount; //데이터 총 개수
    }

    @Data
    public static class Items{
        @JsonProperty("item")
        @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
        private List<FlightInfoResponse> item; // 항공편 정보
    }
}
