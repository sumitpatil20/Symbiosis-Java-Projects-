package com.app;
class MainThread implements Runnable{

	@Override
	public void run() {
		// TODO Auto-generated method stub
		try {
			Thread t = Thread.currentThread();
			System.out.println(t.getName()+":"+ t.getPriority());
			Thread.sleep(3000);
		}
		catch(Exception e ) {
			e.printStackTrace();
		}
	}
	
}
public class ThreadNameandPriorityDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     MainThread mainThread = new MainThread();
     Thread t1 = new Thread(mainThread);
     t1.setName("Raj");
     t1.setPriority(Thread.MIN_PRIORITY);
     t1.start();
     Thread t2 = new Thread(mainThread);
     t2.setName("Sumit");
     t2.setPriority(Thread.MAX_PRIORITY);
     t2.start();
     Thread t3 = new Thread(mainThread);
     t3.setName("Snehal");
     t3.start();
     Thread t4 = new Thread(mainThread);
     t4.setName("Tanmay");
     t4.setPriority(8);
     t4.start();
     
     
	}

}
