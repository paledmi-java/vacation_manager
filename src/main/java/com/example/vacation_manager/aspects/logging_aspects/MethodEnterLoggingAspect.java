package com.example.vacation_manager.aspects.logging_aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Aspect
public class MethodEnterLoggingAspect {

    @Before("com.example.vacation_manager.aspects.Pointcuts.allServiceMethodsPointcut()")
    public void beforeAllServiceMethodsLoggingAdvice(JoinPoint joinPoint){
        MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
        String methodName = methodSignature.getName();
        String[] params = methodSignature.getParameterNames();

        System.out.println("Enter method " + methodName);
        System.out.println("Method params: " + Arrays.toString(params));

    }
}
