package tn.esprit.moatazachour4ssa15.Config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class ExceptionHandlingAspect {

    /** Toutes les methodes des classes du package Services et de ses sous-packages. */
    @Pointcut("execution(* tn.esprit.moatazachour4ssa15.Services..*.*(..))")
    public void coucheService() {
    }

    @AfterThrowing(pointcut = "coucheService()", throwing = "exception")
    public void logException(JoinPoint joinPoint, Throwable exception) {
        String methode = joinPoint.getSignature().toShortString();
        log.error("[AOP-ERR] Exception dans {} : {} - message : {}",
                methode, exception.getClass().getSimpleName(), exception.getMessage());
    }
}
