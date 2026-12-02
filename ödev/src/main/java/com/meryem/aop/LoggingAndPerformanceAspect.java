package com.meryem.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import java.util.logging.Logger;
import java.util.logging.FileHandler;
import java.util.logging.SimpleFormatter;

@Aspect
public class LoggingAndPerformanceAspect {

    private static final Logger logger = Logger.getLogger("AOP_Logger");

    static {
        try {
            FileHandler fh = new FileHandler("pca_aop_project.log", true);
            fh.setFormatter(new SimpleFormatter());
            logger.addHandler(fh);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Pointcut("execution(* com.meryem.service.*.*(..))")
    public void serviceMethods() {}

    @Around("serviceMethods()")
    public Object profileAndLogMethods(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        long startTime = System.nanoTime();

        try {
            Object result = joinPoint.proceed();
            long endTime = System.nanoTime();
            long executionTimeMs = (endTime - startTime) / 1_000_000;
            logger.info("[BASARILI] Metot tamamlandi: " + methodName + " | Süre: " + executionTimeMs + " ms");
            return result;
        } catch (Exception e) {
            logger.severe("[HATA] Metot hata firlatti: " + methodName + " | Hata: " + e.getMessage());
            throw e;
        }
    }
}

