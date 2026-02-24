package com.app;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class FileReaderDemo {

	public static void main(String[] args) throws IOException{
		// TODO Auto-generated method stub
    File file = new File("D:\\SDAXTJ180.txt");
    FileReader fr = new FileReader(file);
    //int d = fr.read();
    //System.out.println((char)d);
    int d;
    while((d = fr.read())!= -1) {
    	System.out.print((char)d);
    }
	}

}
