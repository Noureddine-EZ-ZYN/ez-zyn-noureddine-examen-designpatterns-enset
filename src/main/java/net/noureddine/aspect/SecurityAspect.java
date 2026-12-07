package net.noureddine.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

@Aspect
public class SecurityAspect {

    @Around(
            "execution(* net.noureddine.model.Expedition.expedier(..))"
                    + " || execution(* net.noureddine.model.Expedition.confirmerLivraison(..))"
    )
    public Object verifierAcces(ProceedingJoinPoint joinPoint)
            throws Throwable {

        String role = SecurityContext.getRole();

        if (!"AGENT".equals(role)) {
            throw new SecurityException(
                    "Acces refuse : seul un AGENT peut effectuer cette operation."
            );
        }

        return joinPoint.proceed();
    }
}