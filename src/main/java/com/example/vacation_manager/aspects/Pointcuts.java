package com.example.vacation_manager.aspects;

import org.aspectj.lang.annotation.Pointcut;


public class Pointcuts {

    @Pointcut("execution(* com.example.vacation_manager.service..*(..))")
    public void allServiceMethodsPointcut(){}
}
