package org.example.session07_bb4.service;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionLoggingAspect {
    private static final Logger logger = LoggerFactory.getLogger(ExceptionLoggingAspect.class);
    @AfterThrowing(pointcut = "execution(* org.example.session07_bb4.service..*(..))", throwing = "ex")
    public void logException(JoinPoint joinPoint, Exception ex) {
        logger.error("EXCEPTION tại method: {} | message: {}",
                joinPoint.getSignature().toShortString(),
                ex.getMessage(), ex
        );
    }
}
