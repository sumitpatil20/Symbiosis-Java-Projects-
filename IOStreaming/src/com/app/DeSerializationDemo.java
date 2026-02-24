package com.app;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeSerializationDemo {

	public static void main(String[] args) throws IOException , ClassNotFoundException{
		// TODO Auto-generated method stub
		File file = new File("D:/employeData.txt");     //here we open the file
	    FileInputStream fis = new FileInputStream(file);    // here we read the file
	    ObjectInputStream ois = new ObjectInputStream(fis);
	    Object o =ois.readObject();     //upcasting
	    
	    Employee s = (Employee)o;     //downcasting
	    
	    System.out.println(s);
	}

}
