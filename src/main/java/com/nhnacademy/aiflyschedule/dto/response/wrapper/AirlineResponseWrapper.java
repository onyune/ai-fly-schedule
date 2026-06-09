package com.nhnacademy.aiflyschedule.dto.response.wrapper;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.nhnacademy.aiflyschedule.dto.response.AirlineInfoResponse;
import com.nhnacademy.aiflyschedule.dto.response.AirportInfoResponse;
import com.nhnacademy.aiflyschedule.dto.response.ApiResponseHeader;
import java.util.List;
import lombok.Data;

@Data
public class AirlineResponseWrapper {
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
    }

    @Data
    public static class Items{
        @JsonProperty("item")
        @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
        private List<AirlineInfoResponse> item;
    }
}
