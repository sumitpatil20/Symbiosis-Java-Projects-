package app;

public class BlackTea implements Tea{

		@Override
		public void steps(){
			// TODO Auto-generated method stub
			System.out.println(" Steps to make Black Tea");
			System.out.println("1. Take some Water");
			System.out.println("2. Take some Tea Powder");
			System.out.println("3. Take some Sugar");
			System.out.println("Wait for 5 minutes");
			System.out.println("Your Black Tea is ready");
		}

		@Override
		public void benefits() {
			// TODO Auto-generated method stub
			System.out.println("Black Tea is Best for mood referesh");
		}

	}


