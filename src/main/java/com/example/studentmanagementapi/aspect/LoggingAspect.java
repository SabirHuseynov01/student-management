package com.example.studentmanagementapi.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Pointcut("execution(* com.example.studentmanagementapi.service.impl.*.*(..))")
    public void serviceLayer() {}

    @Around("serviceLayer()")
    public Object log(ProceedingJoinPoint joinPoint) throws Throwable {

        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        String params = Arrays.toString(joinPoint.getArgs());

        log.debug("► {}.{}() başladı | parametrlər: {}", className, methodName, params);

        long start = System.currentTimeMillis();

        try {
            Object result = joinPoint.proceed();
            long duration = System.currentTimeMillis() - start;

            log.info("✔ {}.{}() tamamlandı | müddət: {} ms | nəticə: {}",
                    className, methodName, duration, result);

            return result;

        } catch (Exception e) {
            long duration = System.currentTimeMillis() - start;

            log.error("✘ {}.{}() xəta | müddət: {} ms | xəta: {}",
                    className, methodName, duration, e.getMessage());

            throw e;
        }
    }
}
