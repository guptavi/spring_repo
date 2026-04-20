package com.javatechie.customAnnotation;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Aspect
@Component
public class LogExecutionTimeAspect {

    @Around("@annotation(trackTime)")
    public Object logExecutionTime(ProceedingJoinPoint jp,TrackTime trackTime) throws Throwable {

        long start = System.currentTimeMillis();
        Object result  = jp.proceed();
        long timeTaken = System.currentTimeMillis()-start;
        long threshold = trackTime.threshold();
        if (threshold == 0 || timeTaken >= threshold) {
            System.out.println("Slow method detected");
        }

    return result;
    }
}
