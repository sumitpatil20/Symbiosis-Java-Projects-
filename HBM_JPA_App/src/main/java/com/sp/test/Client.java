package com.sp.test;

import com.sp.Course;
import com.sp.util.DBUtil;

import jakarta.persistence.EntityManager;

public class Client {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		InsertRecord();
		displayRecord();
	}

	private static void InsertRecord() {
		EntityManager manager = DBUtil.getConnection();
		manager.getTransaction().begin();
		
		Course course = new Course("Full Stack Python", "Python & Angular", 4);
		manager.persist(course);
		manager.getTransaction().commit();
		System.out.println("Success.....!");
		manager.close();
	}
	
	private static void displayRecord() {
		EntityManager manager = DBUtil.getConnection();
		manager.getTransaction().begin();
		Long key = Long.valueOf(1);
		Course c =manager.find(Course.class, key);
		System.out.println(c);
	}

}

