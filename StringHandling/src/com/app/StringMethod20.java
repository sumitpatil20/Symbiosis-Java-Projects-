package com.app;

public class StringMethod20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      String s = "mayur";
      char ch = s.charAt(4);                  //1.Returns the char value at the specified index
      System.out.println(ch);
      int a = s.codePointAt(4);               //2.Returns the character (Unicode code point) at the specified index
      System.out.println(a);                
      int b = s.codePointBefore(4);          //3.Returns the character (Unicode code point) before the specified index.
      System.out.println(b);
      int c = s.codePointCount(0, 4);        //4.Returns the number of Unicode code points in the specified text range of this String.
      System.out.println(c);
      
      String s2 = "madhur";
      int d = s.compareTo(s2);            //5.Compares two strings lexicographically.
      System.out.println(d);
      String s3 = "Sumit";
      String s4 = "Sumit";
      int e = s3.compareTo(s4);        
      System.out.println(e);
      int f = s2.compareToIgnoreCase(s);    //6.Compares two strings lexicographically, ignoring case differences.
      System.out.println(f);
      int g = s3.compareToIgnoreCase(s4);
      System.out.println(g);
      System.out.println("--------------------------------");
      String s5 = s.concat(s2);           //7.Concatenates the specified string to the end of this string.
      System.out.println(s5);
      boolean h = s.contains("ma");       //8.Returns true if and only if this string contains the specified sequence of char values.
      System.out.println(h);
      boolean i = s.contains("su");
      System.out.println(i);
      boolean j = s3.contentEquals(s4);    //9.Compares this string to the specified CharSequence
      System.out.println(j);
      StringBuffer sb = new StringBuffer("Hello");
      boolean k = s3.contentEquals(sb);           //10.Compares this string to the specified StringBuffer.
      System.out.println("k "+k);
      StringBuffer sb1 = new StringBuffer("Sumit");
      boolean p = s3.contentEquals(sb1);
      System.out.println(p);
      System.out.println("--------------------------------");
      boolean l = s.endsWith("r");               //11.Tests if this string ends with the specified suffix.
      System.out.println(l);
      boolean m = s.endsWith("y");
      System.out.println(m);
      boolean n = s.equalsIgnoreCase(s2);       //12.Compares this String to another String, ignoring case considerations.
      System.out.println(n);
      boolean o = s3.equalsIgnoreCase(s4);
      System.out.println(o);
      byte[] q = s.getBytes();              //13.Encodes this String into a sequence of bytes using the platform's default charset, storing the result into a new byte array.
      System.out.println("q "+q);
      int r = s.hashCode();                 //14.Returns a hash code for this string.
      System.out.println(r);
      
      int u = s2.indexOf('a');          //15.Returns the index within this string of the first occurrence of the specified character.
      System.out.println("Res "+u);
      int v = s2.indexOf('r');
      System.out.println("Res = "+v);
      String s6 = "India is my Country ";
      int w = s6.indexOf('i');
      System.out.println(w);
      int x = s6.indexOf('i',4);           //16.Returns the index within this string of the first occurrence of the specified character, starting the search at the specified index.
      System.out.println(x);
      int y = s.indexOf("ur");          //17.Returns the index within this string of the first occurrence of the specified substring.
      System.out.println(y);
      int z = s.indexOf("ay");
      System.out.println(z);
      
      String str1 = new String("Sumit");
      String str2 = "Sumit";
      String str3 = str1.intern();    //18.Returns a canonical representation for the string object.
       //The String.intern() method in Java is used to manage memory by ensuring that only one instance of a string with a particular value exists in the String pool
      if(str1==str2)
    	  System.out.println("Right");
      else
    	  System.out.println("Wrong");
      
      if(str2==str3)
    	  System.out.println("Right");
      else
    	  System.out.println("Wrong");
      
      String st ="";
      boolean b2 = st.isEmpty();    //19.Returns true if, and only if, length() is 0.
      System.out.println(b2);
      boolean bl = str1.isEmpty();
      System.out.println(bl);
      
      String date = String.join("-","2025","08","11");  //20.Returns a new String composed of copies of the CharSequence elements joined together with a copy of the specified delimiter.
      System.out.println(date);

      
      
	}

}
