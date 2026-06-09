package com.nhnacademy.aiflyschedule.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nhnacademy.aiflyschedule.config.DataGoKrApiProperties;
import com.nhnacademy.aiflyschedule.dto.response.AirlineInfoResponse;
import com.nhnacademy.aiflyschedule.dto.response.AirportInfoResponse;
import com.nhnacademy.aiflyschedule.dto.response.wrapper.AirlineResponseWrapper;
import com.nhnacademy.aiflyschedule.dto.response.wrapper.AirportResponseWrapper;
import com.nhnacademy.aiflyschedule.dto.response.wrapper.ApiResponseWrapper;
import com.nhnacademy.aiflyschedule.dto.response.FlightInfoResponse;
import java.net.URI;
import java.util.Collections;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

@Slf4j
@Service
@RequiredArgsConstructor
public class ApiClientService {

    private final DataGoKrApiProperties apiProperties;
    private final RestClient restClient = RestClient.create();
    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * 항공편 스케줄 조회
     *
     * @param depAirportId 출발 공항 ID (예: NAARKJJ)
     * @param arrAirportId 도착 공항 ID (예: NAARKPC)
     * @param date         조회 일자 (YYYYMMDD)
     * @return 항공편 정보 목록
     */
    public List<FlightInfoResponse> getFlightSchedule(
            String depAirportId,
            String arrAirportId,
            String date
    ){
        try{
            String url = UriComponentsBuilder.fromUriString(apiProperties.getUrl()+"/GetFlightOpratInfoList")
                    .queryParam("serviceKey", apiProperties.getServiceKey())
                    .queryParam("depAirportId", depAirportId)
                    .queryParam("arrAirportId", arrAirportId)
                    .queryParam("depPlandTime", date)
                    .queryParam("_type", "json")
                    .build(true)
                            .toUriString();
            log.info("API 호출: {}", url);

            ApiResponseWrapper responseWrapper = restClient.get()
                    .uri(URI.create(url))
                    .retrieve()
                    .body(ApiResponseWrapper.class);

            if(responseWrapper != null && responseWrapper.getResponse() != null && responseWrapper.getResponse().getBody() != null){
                String resultCode = responseWrapper.getResponse().getHeader().getResultCode();

                if("00".equals(resultCode)){
                    List<FlightInfoResponse> items = responseWrapper.getResponse().getBody().getItems().getItem();
                    log.info("항공편 {}건 조회 완료",items.size());
                    return items;
                }else{
                    log.error("API 에러: {} - {}", resultCode,
                            responseWrapper.getResponse().getHeader().getResultMessage());
                }
            }
            return Collections.emptyList();

        }catch(Exception e){
            log.error("API 호출 실패", e);
            return Collections.emptyList();
        }
    }

    /**
     * 전체 공항 목록 조회
     */
    @Cacheable(value = "airportListCache")
    public List<AirportInfoResponse> getAirportList(){
        try{
            String url = UriComponentsBuilder.fromUriString(apiProperties.getUrl() + "/GetArprtList")
                    .queryParam("serviceKey", apiProperties.getServiceKey())
                    .queryParam("_type", "json")
                    .build(true)
                    .toUriString();
            log.info("API 호출: {}", url);

            AirportResponseWrapper responseWrapper = restClient.get()
                    .uri(URI.create(url))
                    .retrieve()
                    .body(AirportResponseWrapper.class);

            if(responseWrapper != null && responseWrapper.getResponse() != null && responseWrapper.getResponse().getBody() != null){
                List<AirportInfoResponse> airports = responseWrapper.getResponse().getBody().getItems().getItem();
                log.info("공항 {}건 조회 완료", airports.size());
                return airports;
            }

            return Collections.emptyList();
        }catch(Exception e){
            log.error("공항 목록 조회 실패", e);
            return Collections.emptyList();
        }
    }
    /**
     * 전체 항공사 목록 조회
     */

    public List<AirlineInfoResponse> getAirlineList(){
        try{
            String url = UriComponentsBuilder.fromUriString(apiProperties.getUrl() + "/GetAirmanList")
                    .queryParam("serviceKey", apiProperties.getServiceKey())
                    .queryParam("_type", "json")
                    .build(true)
                    .toUriString();
            log.info("API 호출: {}", url);

            AirlineResponseWrapper responseWrapper = restClient.get()
                    .uri(URI.create(url))
                    .retrieve()
                    .body(AirlineResponseWrapper.class);

            if(responseWrapper != null && responseWrapper.getResponse() != null && responseWrapper.getResponse().getBody() != null){
                List<AirlineInfoResponse> airline = responseWrapper.getResponse().getBody().getItems().getItem();
                log.info("항공사 {}건 조회 완료", airline.size());
                return airline;
            }

            return Collections.emptyList();
        }catch(Exception e){
            log.error("항공사 목록 조회 실패", e);
            return Collections.emptyList();
        }
    }
}
