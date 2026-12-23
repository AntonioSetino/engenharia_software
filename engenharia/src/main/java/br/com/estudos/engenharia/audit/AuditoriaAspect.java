package br.com.estudos.engenharia.audit;

import java.util.Arrays;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Aspect
@Component
public class AuditoriaAspect {

	private final AuditoriaService auditoriaService;
	
    @AfterReturning(pointcut = "@annotation(br.com.estudos.engenharia.audit.Auditavel)", returning = "result")
    public void auditCreation(JoinPoint joinPoint, Object result) {
    	
    	MethodSignature assinaturaMetodo = (MethodSignature) joinPoint.getSignature();
    	Auditavel auditavel = assinaturaMetodo.getMethod().getAnnotation(Auditavel.class);
    	
    	auditoriaService.salvar(auditavel.classe(), joinPoint.getSignature().getName(), 
    			Arrays.stream(joinPoint.getArgs()).filter(arg -> arg != null).map(arg -> arg.toString()).toList().toString());
    }
	
}
