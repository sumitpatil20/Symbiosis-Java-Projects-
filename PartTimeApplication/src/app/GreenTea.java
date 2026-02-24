package app;

public class GreenTea implements Tea{

		@Override
		public void steps(){
			// TODO Auto-generated method stub
			System.out.println(" Steps to make Green Tea");
			System.out.println("1. Take some Water");
			System.out.println("2. Take 1 Green Tea Bag");
			System.out.println("Wait for 2 minutes");
			System.out.println("Your Green Tea is ready");
		}

		@Override
		public void benefits() {
			// TODO Auto-generated method stub
			System.out.println("Green Tea is Best for GYM Member");
		}

	}



