package com.app.aspect;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;

public class CacheAdvice implements MethodInterceptor {         //MethodInterceptor is a class present in aop
private Map<String,Float> cache = new HashMap<String,Float>();
@Override
public Object invoke(MethodInvocation invocation) throws Throwable
 {
	// TODO Auto-generated method stub
	String key = invocation.getMethod().getName()+Arrays.toString(invocation.getArguments());
	if(!cache.containsKey(key)) {
		Object retVal = invocation.proceed();        
		cache.put(key, (Float)retVal);
		System.out.println("From target Method");
		return retVal;
	}
	System.out.println("From Cache");
	return cache.get(key);            //Object is a parent class so it can return its child class type
}
}
