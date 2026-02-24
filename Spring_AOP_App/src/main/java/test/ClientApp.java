package test;

import java.lang.reflect.Proxy;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.app.service.IntrAmtCalculator;

public class ClientApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     //create IOC Container
		ApplicationContext ctx = new ClassPathXmlApplicationContext("ApplicationContext7.xml");
		// get Bean
		IntrAmtCalculator proxy = ctx.getBean("pfb",IntrAmtCalculator.class);
		System.out.println("proxy object class Name"+proxy.getClass());
		//Call b method
		float intrAmt = proxy.calcIntrAmt(100000, 4, 24);
		System.out.println("Interest Amount is "+intrAmt);
		System.out.println("-----------------------------");
		float intAmt1 = proxy.calcIntrAmt(100000, 2, 24);       // It will print cache if in middle the value is as same as previous one 
		System.out.println("Interest Amount is "+intrAmt);
	}
}
