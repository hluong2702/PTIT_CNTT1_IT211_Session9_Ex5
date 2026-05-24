package org.example.ptit_cntt1_it211_session9_ex5.aspect;

import java.util.UUID;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SystemFailureMonitorAspect {

    private static final Logger log = LoggerFactory.getLogger(SystemFailureMonitorAspect.class);

    @AfterThrowing(
            pointcut = "execution(* org.example.ptit_cntt1_it211_session9_ex5.service.OrderService.*(..))",
            throwing = "ex")
    public void monitorSystemFailure(JoinPoint joinPoint, Throwable ex) {
        MDC.put("requestId", UUID.randomUUID().toString());
        try {
            log.error("Request failed at {}.{}: {}",
                    joinPoint.getSignature().getDeclaringTypeName(),
                    joinPoint.getSignature().getName(),
                    ex.getMessage(),
                    ex);
        } finally {
            MDC.clear();
        }
    }
}
