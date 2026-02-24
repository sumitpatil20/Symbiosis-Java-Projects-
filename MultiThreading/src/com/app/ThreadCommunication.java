package com.app;
class Bank{
	float balance;
	public Bank(float balance) {
		super();
		this.balance = balance;
	}
	synchronized void withdraw(float amount) throws InterruptedException{
		System.out.println("Coming for withdraw method .....");
		if(amount>balance) {
			System.out.println("Your withdraw is big than account balance");
			System.out.println("Deposit first");
			wait();
		}
		balance -= amount;
		System.out.println("Withdraw amount is done");
	}
	synchronized void deposit(float amount) {
		System.out.println("Coming for deposit method .....");
		balance += amount;
		System.out.println("Deposit completed");
		notify();
		
	}
}
public class ThreadCommunication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     Bank b = new Bank(50000);
     new Thread() { 
    	 public void run() {
    		 try {
    			 Thread.sleep(5000);
    		     b.withdraw(70000);
    	     }
    		 catch(InterruptedException e) {
    			e.printStackTrace(); 
    		 }
     }  	 
     }.start();
     new Thread() {                                         //Anonymous Thread
    	 public void run() {
    		 try {
    			 Thread.sleep(4000);
    	     }
    		 catch(InterruptedException e) {
    			e.printStackTrace(); 
    		 }
		     b.deposit(50000);
     }  	 
     }.start();
	}

}
