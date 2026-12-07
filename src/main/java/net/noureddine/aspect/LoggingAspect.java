package net.noureddine.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

@Aspect
public class LoggingAspect {

    @Around("execution(* net.noureddine.model..*(..))")
    public Object journaliser(ProceedingJoinPoint joinPoint)
            throws Throwable {

        String methode = joinPoint.getSignature().getName();

        try {
            Object resultat = joinPoint.proceed();

            System.out.println(
                    "[LOG] Méthode : " + methode
                            + " | Résultat : SUCCÈS"
            );

            return resultat;

        } catch (Throwable exception) {

            System.out.println(
                    "[LOG] Méthode : " + methode
                            + " | Résultat : EXCEPTION"
                            + " | Message : " + exception.getMessage()
            );

            throw exception;
        }
    }
}