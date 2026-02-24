package app;

public class MilkTea implements Tea{

	@Override
	public void steps() {
		// TODO Auto-generated method stub
		System.out.println(" Steps to make Milk Tea");
		System.out.println("1. Take some Water");
		System.out.println("2. Take some Tea Powder");
		System.out.println("3. Take some Sugar");
		System.out.println("4. Add Some Milk");
		System.out.println("Wait for 5 minutes");
		System.out.println("Your Milk Tea is ready");
	}

	@Override
	public void benefits() {
		// TODO Auto-generated method stub
		System.out.println("Best for mood referesh");
	}

}
