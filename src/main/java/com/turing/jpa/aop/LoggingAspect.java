//package com.turing.jpa.aop;
//
//import org.aopalliance.aop.Advice;
//import org.aopalliance.intercept.Joinpoint;
//import org.aspectj.lang.JoinPoint;
//import org.aspectj.lang.ProceedingJoinPoint;
//import org.aspectj.lang.annotation.After;
//import org.aspectj.lang.annotation.AfterReturning;
//import org.aspectj.lang.annotation.AfterThrowing;
//import org.aspectj.lang.annotation.Around;
//import org.aspectj.lang.annotation.Aspect;
//import org.aspectj.lang.annotation.Before;
//import org.springframework.context.annotation.Configuration;
//
//import lombok.extern.slf4j.Slf4j;
//
//@Configuration
//@Slf4j
//@Aspect
//public class LoggingAspect {
//	
//     @Before("execution(* com.turing.jpa.controller.*.*(..))")// execution is More precise, can filter by return type, method name, params
//     public void logBefore(JoinPoint  joinPoint) {
//        log.info("Before method: {}" + joinPoint.toString());
//     }
//
////	 @Before ("within(com.turing.jpa..*)") // use execution for to get more information bec within is a class/type base 
////	 public void withinBefore(JoinPoint  joinPoint) {
////		 log.info("Before method: {} with Within " + joinPoint.toString());
////	 }
////	 
//	 @After ("execution(* com.turing.jpa.controller.*.*(..))") 
//	 public void logAfter(JoinPoint  joinPoint) {
//		 log.info("After method: {}"  + joinPoint.toString());
//	 }
//	 	 
//	 @AfterReturning (pointcut = "execution(* com.turing..controller.*.*(..))", returning = "retVal") 
//	 public void afterReturnCheck(Object retVal) {
//		 log.info("After return : {}" + retVal );
//	 }
//	 /*
//	 returning = "retVal":
//	 This tells Spring AOP to capture the return value of the matched method and pass it into your advice method.
//	 The parameter name in your method must exactly match this string: Object retVal.
//	 */
//
//	    @AfterThrowing(pointcut = "execution(* com.turing.javaee7.jpa.controller.*.*(..))",throwing = "exception")
//			public void doRecoveryActions(Exception exception) {
//	    	log.info("In Aspect @AfterThrowing "+exception.getMessage());
//		}
//	    /*
//	     * @AfterThrowing is used in Service level fail, if fail send log , notifications, and error code......
//	     */
//	    
////    @Around("execution(* com.turing.jpa.service..*.*(..))")
//	    @Around("execution(* com.turing.jpa.service..*(..))")
//	public Object doBasicProfiling(ProceedingJoinPoint pjp) throws Throwable {
//    	/*
//    	 * ProceedingJoinPoint pjp gives you access to the method being called, its parameters, target object, etc.
//    	 * You must call pjp.proceed() to actually execute the method, otherwise the original method w
//    	 */ 
//    	
//    	log.info("In Aspect @Around before "+pjp.toString());
//		
//    	for(Object param : pjp.getArgs())
//    	{
//    		log.info("Paramter "+param);
//    	}
//    	/*
//    	 * Loops through all method arguments and logs them. pjp.getArgs() returns an array of parameters.
//    	 */
//    	
//    	log.info("Proxy "+ pjp.getThis().toString());
//    	log.info("Target "+ pjp.getTarget().toString());
//    	log.info("Siganture name "+ pjp.getSignature().getName());
//    	log.info("getDeclaringType "+ pjp.getSignature().getDeclaringType());
//    	/*
//    	 * pjp.getThis() → the proxy object (Spring AOP proxy).
//    	 * pjp.getTarget() → the real target object.
//    	 * pjp.getSignature().getName() → method name.
//    	 * pjp.getSignature().getDeclaringType() → class where the method is declared.
//    	 */
//    	
//    	Object retVal =null;
//    	retVal = pjp.proceed();
//		/*
//		 * Executes the actual target method and stores the return value.
//		 * proceed() can also throw exceptions; that’s why the method has throws Throwable.
//		 * In @Around if this not code contain, the target method will not work.
//		 */
//		log.info("In Aspect @Around after "+pjp.toString() +" return "+retVal);
//		return retVal;
//	}
//}
