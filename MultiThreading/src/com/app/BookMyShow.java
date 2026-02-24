package com.app;
public class BookMyShow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TicketBooking tb = new TicketBooking(12,5);
		Thread t1 = new Thread(tb);
	     t1.setName("Raj");
	     t1.setPriority(Thread.MIN_PRIORITY);
	     t1.start();
	     Thread t2 = new Thread(tb);
	     t2.setName("Sumit");
	     t2.setPriority(Thread.MAX_PRIORITY);
	     t2.start();
	     Thread t3 = new Thread(tb);
	     t3.setName("Snehal");
	     t3.start();
	     Thread t4 = new Thread(tb);
	     t4.setName("Tanmay");
	     t4.setPriority(8);
	     t4.start();
	}

}
