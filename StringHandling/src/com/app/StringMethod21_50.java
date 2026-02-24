package com.app;

public class StringMethod21_50 {
	public static void main(String[] args) {
	String s = "Tanmay";
	String s1 ="Tanvi";
    int a = s.lastIndexOf('a');   //21.Returns the index within this string of the last occurrence of the specified character.
    System.out.println(a);
    int b = s.lastIndexOf('n');
    System.out.println(b);
    int c = s.length();      //22.Returns the length of this string.
    System.out.println(c);
    boolean d = s.matches(s1);   //23.Tells whether or not this string matches the given regular expression.
    System.out.println(d);
    boolean e = s.matches(s);
    System.out.println(e);
    System.out.println("--------------------");
    String s2=s1.replace('v','m');   //24.Returns a string resulting from replacing all occurrences of oldChar in this string with newChar.
    System.out.println(s2);
    boolean f =s.startsWith("Ta");   //25.Tests if this string starts with the specified prefix.
    System.out.println(f);
    boolean g =s.startsWith("we");
    System.out.println(g);
    CharSequence h = s.subSequence(2, 5);   //26.Returns a character sequence that is a subsequence of this sequence.
    System.out.println(h);
    String i = s.substring(2);     //27.Returns a string that is a substring of this string.
    System.out.println(i);
    String j = s.substring(2,4);   //28.Returns a string that is a substring of this string.
    System.out.println(j);
    String s3 ="SUMIT";
    System.out.println(s3);
    String s4= s3.toLowerCase();   //29.Converts all of the characters in this String to lower case using the rules of the default locale.
    System.out.println(s4);
    System.out.println(s4.toString());   //30.This object (which is already a string!) is itself returned.
    String s5 ="rugved";
    String s6=s5.toUpperCase();      //31.Converts all of the characters in this String to upper case using the rules of the default locale.
    System.out.println(s6);
    String s7 = "Sumit Vijay Patil";
    String s8 = s7.indent(3);   //32.
    System.out.println(s8);
    System.out.println(s.valueOf(f));   //33.Returns the string representation of the boolean argument.
    System.out.println(s.compareToIgnoreCase(s1));
    
	}
  
}
