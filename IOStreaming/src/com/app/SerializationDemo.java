package com.app;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SerializationDemo {

	public static void main(String[] args) throws IOException{
		// TODO Auto-generated method stub
    File file = new File("D:/employeData.txt");           //here we want to write the file 
    FileOutputStream fos = new FileOutputStream(file);    // here file is open in the form of object
    ObjectOutputStream ois = new ObjectOutputStream(fos);   //
    Employee emp = new Employee();
    emp.setEmpId(101);
    emp.setEmpName("Raj");
    emp.setEmpSal(2020);
    ois.writeObject(emp);
    ois.close();
    fos.close();
    System.out.println("success");
    
	}

}
