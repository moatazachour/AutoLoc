package tn.esprit.moatazachour4ssa15.Config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class PerformanceAspect {

    /** Toutes les methodes des classes du package Services et de ses sous-packages. */
    @Pointcut("execution(* tn.esprit.moatazachour4ssa15.Services..*.*(..))")
    public void coucheService() {
    }

    @Around("coucheService()")
    public Object mesurerDuree(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        String methode = proceedingJoinPoint.getSignature().toShortString();
        long debut = System.currentTimeMillis();
        try {
            Object resultat = proceedingJoinPoint.proceed();
            long duree = System.currentTimeMillis() - debut;
            log.info("[AOP-PERF] {} : {} ms", methode, duree);
            if (duree > 1000) {
                log.warn("[AOP-PERF] ALERTE : {} est lente, elle depasse 1000 ms ({} ms)", methode, duree);
            }
            return resultat;
        } catch (Throwable throwable) {
            long duree = System.currentTimeMillis() - debut;
            log.info("[AOP-PERF] {} : {} ms (terminee par une exception)", methode, duree);
            throw throwable;
        }
    }
}
