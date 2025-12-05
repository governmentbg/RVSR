package com.fsc.integration.smart.service.configuration.logging;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

import java.util.Arrays;
import java.util.UUID;

/**
 * Aspect for logging execution of service and repository Spring components.
 */
@Aspect
public class LoggingAspect {

    public static final String CORRELATION_ID = "CorrelationId";

    /**
     * Pointcut that matches all Web REST endpoints.
     */
    @Pointcut("within(@org.springframework.web.bind.annotation.RestController *)")
    public void springRestControllersPointcut() {
        // Method is empty as this is just a Pointcut, the implementations are in the advices.
    }

    /**
     * Pointcut that matches all Scheduled jobs.
     */
    @Pointcut("@annotation(org.springframework.scheduling.annotation.Scheduled)")
    public void springScheduledPointcut() {
        // Method is empty as this is just a Pointcut, the implementations are in the advices.
    }

    private Logger logger(JoinPoint joinPoint) {
        return LoggerFactory.getLogger(joinPoint.getSignature().getDeclaringTypeName());
    }

    @AfterThrowing(pointcut = "springRestControllersPointcut()", throwing = "ex")
    public void logRestControllerAfterThrowing(JoinPoint joinPoint, Throwable ex) {
        logAfterThrowing(joinPoint, ex);
    }

    @Around("springRestControllersPointcut()")
    public Object logAroundRestController(ProceedingJoinPoint joinPoint) throws Throwable {
        return logMessage(joinPoint);
    }

    @AfterThrowing(pointcut = "springScheduledPointcut()", throwing = "ex")
    public void logScheduledAfterThrowing(JoinPoint joinPoint, Throwable ex) {
        logAfterThrowing(joinPoint, ex);
    }

    @Around("springScheduledPointcut()")
    public Object logAroundScheduled(ProceedingJoinPoint joinPoint) throws Throwable {

        MDC.put(CORRELATION_ID, UUID.randomUUID().toString());

        return logMessage(joinPoint);
    }


    private Object logMessage(ProceedingJoinPoint joinPoint) throws Throwable {

        Logger log = logger(joinPoint);
        if (log.isDebugEnabled()) {
            log.debug("Enter: {}() with argument[s] = {}", joinPoint.getSignature().getName(), Arrays.toString(joinPoint.getArgs()));
        }
        try {
            Object result = joinPoint.proceed();
            if (log.isDebugEnabled()) {
                log.debug("Exit: {}() with result = {}", joinPoint.getSignature().getName(), result);
            }
            return result;
        } catch (IllegalArgumentException e) {
            log.error("Illegal argument: {} in {}()", Arrays.toString(joinPoint.getArgs()), joinPoint.getSignature().getName());
            throw e;
        }
    }

    private void logAfterThrowing(JoinPoint joinPoint, Throwable ex) {
        logger(joinPoint)
                .error(
                        "Exception in {}() with cause = '{}' and exception = '{}'",
                        joinPoint.getSignature().getName(),
                        ex.getCause() != null ? ex.getCause() : "NULL",
                        ex.getMessage(),
                        ex
            );
    }
}