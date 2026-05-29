package com.example.hackathon.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {
    @Pointcut("execution(* com.example.hackathon.service.*.*(..))")
    public void log(){}

    @Before("log()")
        public void loggingBefore(JoinPoint joinPoint) {
            String methodName = joinPoint.getSignature().getName();
            log.info("Logging Before method: " + methodName);
        }

        @AfterReturning(pointcut = "log()" ,
                returning = "result")
        public void loggingAfterReturning(JoinPoint joinPoint , Object result) {
            String methodName = joinPoint.getSignature().getName();
            log.info("Logging After method: " + methodName);
            log.info("Returning result: " + result);
        }

        @AfterThrowing(pointcut = "log()" , throwing = "ex")
        public void loggingAfterThrowing(JoinPoint joinPoint, Exception ex) {
            String methodName = joinPoint.getSignature().getName();
            log.info("Logging After Exception: " + methodName);
            log.info("Exception: " + ex);
        }
}
