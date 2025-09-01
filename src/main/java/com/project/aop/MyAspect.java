package com.project.aop;

	import org.aspectj.lang.ProceedingJoinPoint;
	 
	import org.aspectj.lang.annotation.Around;
	 
	import org.aspectj.lang.annotation.Aspect;
	 
	import org.slf4j.Logger;
	 
	import org.slf4j.LoggerFactory;
	 
	import org.springframework.stereotype.Component;
	@Aspect
	 
	@Component
	 
	public class MyAspect {
	 
	 
	Logger logger = LoggerFactory.getLogger(MyAspect.class);
	 
	
	@Around("execution(* com.project..*(..))")
	public Object getLogService(ProceedingJoinPoint joinPoint ) throws Throwable {	
	 
		 String methodName =joinPoint.getSignature().getName();
	 
		 logger.info("THE METHOD CALLED IS :{}",methodName);
	 
		 try {
			 Object result  =joinPoint.proceed();
	 
		        if (result == null) {
	 
		            System.out.println("METHOD " + methodName + " EXECUTED SUCCESSFULLY (void return)");
	 
		        } else {
	 
		            System.out.println("METHOD " + methodName + " RETURNED: " + result);
	 
		        }
	 
		        return result;
	 
		    } catch (Throwable e) {
	 
		        System.err.println("METHOD " + methodName + " FAILED WITH ERROR: " + e.getMessage());
	 
		        throw e; // Re-throw the exception
	 
		    }
	 
		}
	 
	}

