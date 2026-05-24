package org.example.ss9_5.aspect;

import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class SystemFailureMonitorAspect {

    @AfterThrowing(pointcut = "execution(* org.example.ss9_5.service.OrderService.*(..))", throwing = "ex")
    public void handleServiceException(JoinPoint joinPoint, Throwable ex) {
        try {
            MDC.put("requestId", UUID.randomUUID().toString());
            log.error("SYSTEM FAILURE | Method: {} | Exception: {} | Message: {}",
                    joinPoint.getSignature().toShortString(),
                    ex.getClass().getSimpleName(),
                    ex.getMessage());
        } finally {
            MDC.clear();
        }
    }

}
