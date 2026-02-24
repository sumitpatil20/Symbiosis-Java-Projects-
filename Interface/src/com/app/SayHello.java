package com.app;
interface Me{
	void sayHi() ;
}
public class SayHello {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Me me =()->{                 //lambda function depends on functional interface . Functional Interface that contains only one abstract method 
	System.out.println("Hi Friends......!");
};
me.sayHi();
	}

}
