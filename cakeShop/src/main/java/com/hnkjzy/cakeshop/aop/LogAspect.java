package com.hnkjzy.cakeshop.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.logging.Logger;

@Aspect
@Component
public class LogAspect {

    private static final Logger logger = Logger.getLogger(LogAspect.class.getName());

    //        controller                                        
    @Pointcut("execution(* com.hnkjzy.cakeshop.controller.*.*(..))")
    public void controllerMethod() {
    }

    @Before("controllerMethod()")
    public void beforeExecution(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        Object[] args = joinPoint.getArgs();
        logger.info("[AOP       ] " + className + "." + methodName + "()         ?       : " + Arrays.toString(args));
    }

    @AfterReturning(pointcut = "controllerMethod()", returning = "result")
    public void afterReturning(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        logger.info("[AOP       ] " + methodName + "()             ,         ? " + result);
    }

    @Around("controllerMethod()")
    public Object aroundExecution(ProceedingJoinPoint pjp) throws Throwable {
        long startTime = System.currentTimeMillis();
        Object result = null;
        try {
            result = pjp.proceed(); //                   
            return result;
        } finally {
            long timeTaken = System.currentTimeMillis() - startTime;
            logger.info("[AOP       ] " + pjp.getSignature().getName() + "()             : " + timeTaken + " ms");
        }
    }
}
