package com.app;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileWriterDemo {

	public static void main(String[] args) throws IOException{
		// TODO Auto-generated method stub
     File file = new File("D:\\SDAXTJ180.txt");
     FileWriter fw = new FileWriter(file,true);      // to append we use true +-
     fw.write(" I am your Java Trainer");
     System.out.println("Success");
     fw.close();

	}

}
