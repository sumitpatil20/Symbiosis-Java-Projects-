package com.java;

class MulIn implements Interface1,Interface2{
	public void m3() {
		System.out.println("I am m3() of Interface1");
	}
    public void m4() {
    	System.out.println("I am m4() of Interface1");
	}
    public void m5() {
    	System.out.println("I am m5() of Interface2");
	}
    public void m6() {
    	System.out.println("I am m6() of Interface2");
	}
    public void m7() {
    	System.out.println("I am m7() of Interface1");
	}
}
public class MultipleInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Interface1 i1=new MulIn();
i1.m3();
i1.m4();
i1.m7();
Interface2 i2 = new MulIn();
i2.m5();
i2.m6();
i2.m7();


	}

}

