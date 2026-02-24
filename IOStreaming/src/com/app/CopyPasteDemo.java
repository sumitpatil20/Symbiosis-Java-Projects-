package com.app;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class CopyPasteDemo {

	public static void main(String[] args) throws IOException, InterruptedException{
		// TODO Auto-generated method stub
    FileInputStream fis = new FileInputStream("D:\\Capge3.jpg");
    FileOutputStream fos = new FileOutputStream("D:\\Ja\\Capge3.jpg");
    int d;
    int count =0;
    while((d = fis.read())!= -1) {
    	fos.write((byte)d);
    	System.out.print((byte)d);
    	if(count == 20) {
    	Thread.sleep(30000);	
    	}
    	count++;	
    }
    fis.close();
    fos.close();
    
	}

}
