package com.java;
class IfaceImplementation implements Iface{
	public void m1() {
		System.out.println("I am m1 of interface and a = "+a);
	}
    public void m2() {
		System.out.println("I am m2 of interface");
	}
}
public class IfaceImp1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Iface i = new IfaceImplementation();
i.m1();
i.m2();
	}

}
