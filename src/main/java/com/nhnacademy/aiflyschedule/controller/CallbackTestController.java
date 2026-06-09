package com.nhnacademy.aiflyschedule.controller;

import com.nhnacademy.aiflyschedule.monitor.PerformanceMonitor;
import com.nhnacademy.aiflyschedule.service.MonitoredChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/callback")
public class CallbackTestController {

    private final MonitoredChatService service;
    private final PerformanceMonitor monitor;

    @GetMapping("/test")
    public String testCallback(@RequestParam String message){
        return service.chatWithMonitoring(message);
    }

    @GetMapping("/monitor")
    public String monitorCallback(){
        monitor.printStatistics();
        return "콘솔창 확인 통계출력";
    }

}
