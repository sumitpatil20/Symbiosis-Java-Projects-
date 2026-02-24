package com.app;
class OuterClass{
	void m1() {
		System.out.println("i am m1 of Outer class");
	}
	class InnerClass{
		void f1() {
			m1();
			System.out.println("i am f1 of inner class");
		}
		static void f2() {
			System.out.println("i am f2 of inner class ");
		}
	}
	void m2() {
		InnerClass in = new InnerClass();
		in.f1();
		System.out.println("i am m2 of outer class");
	}
	static void m3() {
		InnerClass.f2();
	}
	static class StaticInnerClass{
		void k1() {
			m3();
			System.out.println("i am k1 of inner static class ");
		}
	}
}

public class InnerClassDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    OuterClass oc = new OuterClass();       //Outerclass object is created
    OuterClass.InnerClass oic = oc.new InnerClass();     //Innerclass object is created using outerclass object 
    OuterClass.StaticInnerClass osc = new OuterClass.StaticInnerClass();   //StaticInnerclass object can be created directly
    oc.m1();
    oc.m2();
    oc.m3();
    System.out.println("---------------------");
    oic.f1();
    oic.f2();
    osc.k1();
    System.out.println("-----------------------");
    OuterClass.InnerClass.f2();
	}
   
}
