package com.app;
// From java 8 onwards we can define static and default method in interface
public interface MyFace {
	static void m1() {
		System.out.println("I am m1");
	}
	default int m2() {
		System.out.println("I am m2");
		return 0;
	}
public static void main(String[] args) {
	System.out.println("Hello Friends");
	m1();
}
}
