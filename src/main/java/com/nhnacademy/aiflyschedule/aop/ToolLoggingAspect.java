package com.nhnacademy.aiflyschedule.aop;

import com.nhnacademy.aiflyschedule.monitor.PerformanceMonitor;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class ToolLoggingAspect {
    private static final Logger log = LoggerFactory.getLogger(ToolLoggingAspect.class);
    private final PerformanceMonitor monitor;


    @Around("@annotation(org.springframework.ai.tool.annotation.Tool)")
    public Object logToolExecution(ProceedingJoinPoint joinPoint) throws Throwable {
        String toolName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();

        log.info("========================================");
        log.info(" Tool 호출 시작");
        log.info("Tool 이름: {}", toolName);
        log.info("파라미터: {}", args);
        log.info("========================================");

        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long duration = System.currentTimeMillis() - startTime;

        log.info("========================================");
        log.info(" Tool 호출 완료");
        log.info("Tool 이름: {}", toolName);
        log.info("Tool 실행 시간: {}ms", duration);
        log.info("결과 타입: {}", result != null ? result.getClass().getSimpleName() : "null");

        // 결과가 너무 크면 요약해서 로깅
        if (result != null) {
            String resultStr = result.toString();
            if (resultStr.length() > 500) {
                log.info("결과 (요약): {}... (총 {}글자)",
                        resultStr.substring(0, 500), resultStr.length());
            } else {
                log.info("결과: {}", resultStr);
            }
        }
        monitor.recordToolCall(toolName, duration);
        log.info("========================================");
        return result;
    }
}
