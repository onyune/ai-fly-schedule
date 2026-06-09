package com.nhnacademy.aiflyschedule.controller;

import com.nhnacademy.aiflyschedule.service.FunctionCallTestService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
@RequiredArgsConstructor
public class FunctionCallTestController {
    private final FunctionCallTestService functionCallTestService;

    /**
     * Function Calling 테스트
     * GET /api/test/function-calling?message=10과 20d의 합은?
     */
    @GetMapping("/function-calling")
    public String testFunctionCalling(@RequestParam String message){
        return functionCallTestService.testFunctionCalling(message);
    }
}
