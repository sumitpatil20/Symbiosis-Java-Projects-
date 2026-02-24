// Client
package app;
import java.util.Scanner;
public class PremachaChaha {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
    Ramlal ramu = new Ramlal();
    System.out.println("\n 1. Milk  Tea \n 2. Black Tea \n 3. Green Tea");
    System.out.println("---------------------------------------------");
    System.out.println("Sir...! Please give your tea name");
    String teaname = new Scanner(System.in).next();
    ramu.order(teaname);
    
	}

}
