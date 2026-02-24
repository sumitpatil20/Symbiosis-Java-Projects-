package com.java;

abstract class A1{
	abstract void m1();
	void m3() {
		System.out.println("I am Concrete method m1");
	}
	abstract void m2();
	
}
class B1 extends A1{
	void m1() {
		System.out.println("I am Abstract method m1 of B");
	}
	void m2() {
		System.out.println("I am Abstract method m2 of B");
	}
}

public class AbstractionDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     A1 ob= new B1();
     System.out.println("I am main method");
     ob.m1();
     ob.m2();
     ob.m3();
     }

}
