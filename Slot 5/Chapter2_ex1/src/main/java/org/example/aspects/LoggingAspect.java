package org.example.aspects;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Before;


public class LoggingAspect {
    private static final Logger logger = LogManager.getLogger(LoggingAspect.class);

    public LoggingAspect() {
    }

    @Before("execution(* org.example.services.StudentServiceImpl.save*(..))")
    public void logBefore() {
        logger.debug("LoggingAspect: Before method Save Student()");
        System.out.println("LoggingAspect: Before method Save Student()");
    }

    @After("execution(* org.example.services.StudentServiceImpl.save*(..))")
    public void logAfter(JoinPoint joinPoint) {
        logger.debug("LoggingAspect: After method Save Student()");
        System.out.println("LoggingAspect: After method Save Student()");
    }
}
