package com.app;



public class StringManipulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String s ="Raj";
System.out.println(s);
s.concat("java");
System.out.println(s);
String s1= s.concat("java");
System.out.println(s1);
char ch = s1.charAt(5);
System.out.println(ch);
byte[] byts = s1.getBytes(); 
System.out.println(byts);
for(byte b:byts) {
	System.out.print(b);
    System.out.print((char)b);        //byte is converted into character
}
boolean flag = s.contains("j");
System.out.println(flag);

	}

}

