package com.example.session12_ex01.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {
    @Before("execution(* com.example.session12_ex01.controller.*.*(..))")
    public void logBeforeController(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        System.out.println("=== @Before ===");
        System.out.println("Method: " + methodName);
        System.out.println("Arguments: " + Arrays.toString(args));
    }

    @AfterReturning(pointcut = "execution(* com.example.session12_ex01.service.*.*(..))", returning = "result")
    public void logAfterService(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("=== @AfterReturning ===");
        System.out.println("Method: " + methodName);
        System.out.println("Result: " + result);
    }

    @Around("execution(* com.example.session12_ex01.controller.*.*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long endTime = System.currentTimeMillis();

        String methodName = joinPoint.getSignature().getName();
        System.out.println("=== @Around ===");
        System.out.println("Method: " + methodName);
        System.out.println("Execution time: " + (endTime - startTime) + "ms");

        return result;
    }
}