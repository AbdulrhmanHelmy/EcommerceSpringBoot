package com.ecommerce.AOP;

import com.ecommerce.respone.ApiResponse;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.ErrorResponse;

@Aspect
@Component
public class TimeAspect {
    private ThreadLocal<Long> startTime = new ThreadLocal<Long>();

    @Before("execution(* com.ecommerce.Service.*.*(..))")
    public void logTheTime(JoinPoint joinPoint) {
        startTime.set(System.currentTimeMillis());
        Object[] args = joinPoint.getArgs();
        System.out.println("The method  " + joinPoint.getSignature().toShortString() + " comes and takes the args ");
        for (Object a : args) {
            System.out.println(a);
        }
    }

    @After("execution(* com.ecommerce.Service.*.*(..))")
    public void logTheTimeafter(JoinPoint joinPoint) {
        Long end = System.currentTimeMillis();
        long duration = end - startTime.get();
        System.out.println("The method  " + joinPoint.getSignature().toShortString() + " takes: " + duration + " ms");
    }
//
    @Around("execution(* com.ecommerce.Controller.*.*(..))")
    public Object handleApiExceptions(ProceedingJoinPoint joinPoint) throws Throwable {
        try {
            return joinPoint.proceed();
        } catch (Exception ex) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse("Error happened: " + ex.getMessage(),null));
        }
    }
}


