package com.app;

import java.util.ArrayList;

public class ArrayListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   ArrayList<Integer>al= new ArrayList<Integer>();
   al.add(10);
   al.add(20);
   al.add(30);
   al.add(40);
   al.add(50);
   System.out.println(al);
   al.add(2,25);
   System.out.println(al);
   al.addLast(60);
   System.out.println(al);
   al.addFirst(5);
   System.out.println(al);
   System.out.println(al.contains(30));
   System.out.println(al.size());
   al.remove(0);
   System.out.println(al);
   System.out.println(al.reversed());
   al.removeLast();
   System.out.println(al);
   
   ArrayList<Integer>als=(ArrayList<Integer>) al.clone();
   System.out.println(als);
   int num = al.get(3);
   System.out.println(num);
   al.removeAll(al);
   System.out.println(al);
   
   System.out.println("---------------------------------------------");
   ArrayList<String> as = new ArrayList<String>();
   as.add("Sumit");
   as.add("Amit");
   as.add("Rohit");
   as.add("Tanmay");
   as.add("Rahul");
   as.add("Sumit");
   System.out.println(as);
   as.add(2,"Hitesh");
   System.out.println(as);
   as.addFirst("Priyant");
   System.out.println(as);
   as.addLast("Prathmesh");
   System.out.println(as);
   System.out.println(as.contains("Sumit"));
   System.out.println(as.size());
   System.out.println(as.reversed());
   as.remove(7);
   System.out.println(as);

   
	}

}
