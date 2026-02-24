package com.app.aspect;

import java.util.Arrays;

import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;

public class PerformanceMonitoringAdvice implements MethodInterceptor {
private long start,end;
public Object invoke(MethodInvocation invocation)throws Throwable{
	start=System.currentTimeMillis();
	Object retVal=invocation.proceed();
	end=System.currentTimeMillis();
	System.out.println(invocation.getMethod().getName()+" with "
	+Arrays.toString(invocation.getArguments())+" has taken "+(end-start)+" ms for execution");
	return retVal;
	}
}
