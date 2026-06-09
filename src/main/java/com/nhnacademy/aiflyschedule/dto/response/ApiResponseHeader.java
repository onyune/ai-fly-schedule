package com.nhnacademy.aiflyschedule.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ApiResponseHeader {
    @JsonProperty("resultCode")
    private String resultCode; // 결과 코드

    @JsonProperty("resultMsg")
    private String resultMessage; // 결과메시지
}
