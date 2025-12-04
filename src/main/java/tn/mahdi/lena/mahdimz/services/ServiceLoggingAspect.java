package tn.mahdi.lena.mahdimz.services;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ServiceLoggingAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(ServiceLoggingAspect.class);

    // Pointcut: all methods in services package
    @Pointcut("execution(* tn.mahdi.lena.mahdimz.services.*.*(..))")
    public void serviceMethods() {}

    // Before advice: logs method entry and arguments
    @Before("serviceMethods()")
    public void logBefore(org.aspectj.lang.JoinPoint jp) {
        MethodSignature sig = (MethodSignature) jp.getSignature();
        String method = sig.getDeclaringType().getSimpleName() + "." + sig.getName();
        Object[] args = jp.getArgs();
        LOGGER.info("[AOP][BEFORE] Entering {} with args={}", method, args.length == 0 ? "[]" : java.util.Arrays.toString(args));
    }

    // After advice: always runs after method (success or exception)
    @After("serviceMethods()")
    public void logAfter(org.aspectj.lang.JoinPoint jp) {
        MethodSignature sig = (MethodSignature) jp.getSignature();
        String method = sig.getDeclaringType().getSimpleName() + "." + sig.getName();
        LOGGER.info("[AOP][AFTER] Exiting {}", method);
    }

    // AfterReturning: logs the returned value
    @AfterReturning(pointcut = "serviceMethods()", returning = "result")
    public void logAfterReturning(org.aspectj.lang.JoinPoint jp, Object result) {
        MethodSignature sig = (MethodSignature) jp.getSignature();
        String method = sig.getDeclaringType().getSimpleName() + "." + sig.getName();
        LOGGER.info("[AOP][AFTER_RETURNING] {} returned={}", method, result);
    }

    // AfterThrowing: logs exception
    @AfterThrowing(pointcut = "serviceMethods()", throwing = "ex")
    public void logAfterThrowing(org.aspectj.lang.JoinPoint jp, Throwable ex) {
        MethodSignature sig = (MethodSignature) jp.getSignature();
        String method = sig.getDeclaringType().getSimpleName() + "." + sig.getName();
        LOGGER.error("[AOP][AFTER_THROWING] {} threw {}", method, ex.toString());
    }

    // Around: measure execution time
    @Around("serviceMethods()")
    public Object logAround(ProceedingJoinPoint pjp) throws Throwable {
        MethodSignature sig = (MethodSignature) pjp.getSignature();
        String method = sig.getDeclaringType().getSimpleName() + "." + sig.getName();
        long start = System.currentTimeMillis();
        try {
            Object result = pjp.proceed();
            long duration = System.currentTimeMillis() - start;
            LOGGER.info("[AOP][AROUND] {} executed in {} ms", method, duration);
            return result;
        } catch (Throwable t) {
            long duration = System.currentTimeMillis() - start;
            LOGGER.info("[AOP][AROUND] {} threw {} after {} ms", method, t.toString(), duration);
            throw t;
        }
    }
}
