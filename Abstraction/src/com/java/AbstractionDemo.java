package com.java;
abstract class A{
	void m1() {
		System.out.println("I am Concrete method m1");
	}
	abstract void m2();
	
}
class B extends A{
	void m2() {
		System.out.println("I am Abstract method m2");
	}
}
public class AbstractionDemo {
public static void main(String[] args) {
	A oa = new B();
	oa.m1();
	oa.m2();
	
}
}
