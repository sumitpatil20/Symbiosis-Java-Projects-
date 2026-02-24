package com.app.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.app.Person;

public class Client {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext2.xml");
		Person pe = (Person) ctx.getBean("person");
		pe.getAge();
		pe.getAddress();
		pe.getName();
	}

}
