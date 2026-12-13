package tn.esprit.moatazachour4ssa15.Config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    /** Toutes les methodes des classes du package Services et de ses sous-packages. */
    @Pointcut("execution(* tn.esprit.moatazachour4ssa15.Services..*.*(..))")
    public void coucheService() {
    }

    @Before("coucheService()")
    public void logAvantAppel(JoinPoint joinPoint) {
        String methode = joinPoint.getSignature().toShortString();
        log.info("[AOP-LOG] Avant : {} | parametres = {}", methode, formatArguments(joinPoint.getArgs()));
    }

    @After("coucheService()")
    public void logApresAppel(JoinPoint joinPoint) {
        String methode = joinPoint.getSignature().toShortString();
        log.info("[AOP-LOG] Apres : {} | execution terminee", methode);
    }

    /**
     * Formate les arguments sans risque : les valeurs simples sont affichees,
     * les collections sont resumees et les objets metier sont nommes par leur classe.
     * Cela evite les boucles infinies entre entites liees (ex. Vehicule <-> Reservation).
     */
    private String formatArguments(Object[] args) {
        if (args == null || args.length == 0) {
            return "[]";
        }
        return IntStream.range(0, args.length)
                .mapToObj(i -> "arg" + i + "=" + valeurSure(args[i]))
                .collect(Collectors.joining(", ", "[", "]"));
    }

    private String valeurSure(Object valeur) {
        if (valeur == null) {
            return "null";
        }
        if (valeur instanceof CharSequence || valeur instanceof Number || valeur instanceof Boolean
                || valeur instanceof Enum<?> || valeur instanceof java.time.temporal.Temporal
                || valeur instanceof java.util.Date) {
            return String.valueOf(valeur);
        }
        if (valeur instanceof Collection<?> collection) {
            return valeur.getClass().getSimpleName() + "(taille=" + collection.size() + ")";
        }
        if (valeur instanceof Map<?, ?> map) {
            return valeur.getClass().getSimpleName() + "(taille=" + map.size() + ")";
        }
        return valeur.getClass().getSimpleName();
    }
}
