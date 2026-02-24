package com.app.aspect;

import java.util.Arrays;

import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;

public class LogAroundAdvice implements MethodInterceptor {
public Object invoke(MethodInvocation invocation) throws Throwable{
	System.out.println("Entering into "+invocation.getMethod().getName()+"with args "+Arrays.toString(invocation.getArguments()));
	Object args[]=invocation.getArguments();
	if((Float)args[0]<=50000)
		args[1]=((Float)args[1])-1;
	Object retVal = null;
	if(((Float)args[0])<= 0.0f || ((Float)args[1])<=0.0f || ((Float)args[2])<=0.0f){
		throw new IllegalArgumentException("Invalid args in the method call");
	}
	else 
		retVal = invocation.proceed();
	if(((Float)retVal)>=10000)
		retVal =((Float)retVal)+((Float)retVal)*0.1f;
	System.out.println("Leaving from "+invocation.getMethod().getName()+" with args "+Arrays.toString(invocation.getArguments()));
	return retVal;	
}
}
