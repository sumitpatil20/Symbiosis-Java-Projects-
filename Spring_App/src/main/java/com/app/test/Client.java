package com.app.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.app.Welcome;

public class Client {
public static void main(String[] args) {
	ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");
	Welcome welcome = (Welcome) ctx.getBean("wel");
	welcome.getMsg();
}
}
