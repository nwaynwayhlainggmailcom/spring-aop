package com.jdc.demo.aspect;

import com.jdc.demo.formatter.ReportFormatter;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;


@Component
@Aspect
public class ReportLoggerAspects {

    private final ReportFormatter reportFormatter;

    ReportLoggerAspects(ReportFormatter reportFormatter) {
        this.reportFormatter = reportFormatter;
    }
	
	@Pointcut("@annotation(com.jdc.demo.aspect.PerformanceLogger)")
	public void annotationPointCut() {}
	
	@Around("annotationPointCut()")
	public Object loggerAdvice(ProceedingJoinPoint joinPoint) throws Throwable{
		
		String methodName = joinPoint.getSignature().getName();
		long startTime = System.currentTimeMillis();
		Object object = null;
		
		try {
			object =  joinPoint.proceed();
		} catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			long endTime = System.currentTimeMillis();
			System.out.println("Around Advice - %s method take times %s milliseconds".formatted(methodName,(endTime - startTime)));
		}
		return object;
	}

}
