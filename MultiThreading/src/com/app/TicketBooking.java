package com.app;

public class TicketBooking implements Runnable {
    int avlSeats;
    int resSeats;
    public TicketBooking(int avlSeats, int resSeats){
    	super();
    	this.avlSeats = avlSeats;
    	this.resSeats = resSeats;
    }
	@Override
	public synchronized void run() {
		// TODO Auto-generated method stub
		try {
			System.out.println("Available Seats "+avlSeats);
			Thread t = Thread.currentThread();
			System.out.println(t.getName()+"is coming to book"+resSeats);
			if(avlSeats >= resSeats) {
				Thread.sleep(5000);
				System.out.println(resSeats+"Reserved seats for user "+t.getName());
				avlSeats -= resSeats;
			}
			else {
				System.out.println("Sorry Seats are not available");

			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
