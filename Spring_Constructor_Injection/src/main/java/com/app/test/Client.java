package com.app.test;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.app.beans.Marks;
import com.app.beans.Student;

public class Client {
	public static void main(String[] args) {
		BeanFactory factory = new ClassPathXmlApplicationContext("ApplicationContext4.xml");
		Student student = (Student)factory.getBean("st");
		Marks marks = (Marks)factory.getBean("mk");
		Student student1 = (Student)factory.getBean("st1");
		System.out.println(student);
		System.out.println(student1);
		System.out.println(marks);
	}
}
