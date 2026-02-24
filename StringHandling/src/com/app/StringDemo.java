package com.app;

public class StringDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String s = new String("Raj");
String s1 = new String("Java");
String s2 = new String("Raj");
System.out.println(s);
System.out.println(s1);
System.out.println(s2);
System.out.println(s.hashCode());
System.out.println(s1.hashCode());   //represents string in form of numbers
System.out.println(s2.hashCode());

if(s==s2)                              // == to perform operations on address
	System.out.println("Same value");
else
	System.out.println("Different value");

if(s.equals(s2))                      // equals method perform operation on content in string 
	System.out.println("Content same");
else 
	System.out.println("Different ");
String str ="Raj";
String str1 = "Java";
String str2 = "Raj";
if(str==str2)
	System.out.println("Same value");
else
	System.out.println("Different value");
	}

}
