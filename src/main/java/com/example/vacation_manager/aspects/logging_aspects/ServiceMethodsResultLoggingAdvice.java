package com.example.vacation_manager.aspects.logging_aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ServiceMethodsResultLoggingAdvice {

    @AfterReturning(pointcut = "com.example.vacation_manager.aspects.Pointcuts.allServiceMethodsPointcut()",
            returning = "result")
    public void afterReturningAllServiceMethodsLoggingAdvice(JoinPoint joinPoint, Object result){
        MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
        String methodName = methodSignature.getName();
        System.out.println("Result of " + methodName + " method: " + result);
    }
}
