package com.app;

import java.util.Iterator;

class B implements Runnable {
	int a,b;
	
	public B(int a, int b){
		super();
		this.a = a;
		this.b = b;
	}
	
	@Override
	public void run() {
		try {
			Thread.sleep(3000);
			System.out.println("Sum:" + (a+b));
		}catch(Exception e){
			e.printStackTrace();
		}
	}
}
public class MultiThreadDemo {
	
	public static void main(String[] args) throws InterruptedException{
		B ob = new B(10,20);
		for(int i = 1; i <= 300; i++) {
			Thread t = new Thread(ob);
			t.start();
		}
	}
}
