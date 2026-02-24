package com.app;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Set;

public class ArraylistStudent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   ArrayList<Student> ast = new ArrayList<Student>(); 
   Student s1 = new Student(101,"Raj",59.23f,"Jalgaon",1234567);
   Student s2 = new Student(102,"Priya",90.23f,"Nagpur",55868566);
   Student s3 = new Student(103,"Rahul",78.0f,"Pune",54146564);
   Student s4 = new Student(104,"Rugved",93.99f,"Mumbai",21518548);
   Student s5 = new Student(105,"Amit",37.85f,"Thane",45884552);
   Student s6 = new Student(106,"Raj",50.33f,"Jalna",58545555);
   ast.add(s6);   
   ast.add(s5);
   ast.add(s4);
   ast.add(s3);
   ast.add(s2);
   ast.add(s1);
   //ast.add(null);
   System.out.println(ast);
   Iterator<Student> i = ast.iterator();     //Iterator is used for all collection like map,list,stack,queue.
   
   //ListIterator<Student> li = ast.listIterator();
//   while(i.hasNext()) {
//	   Student student =(Student)i.next();
//	   if(student.getName().equals("Raj")) {
//		   System.out.println(student);
//	   }
//   };
   
//   while(i.hasNext()) {
//	   Student student =(Student)i.next();
//	   synchronized (student) {  
//	   if(student.getName().equals("Priya")) {
//		   student.setNumber(12345678);
//		   //System.out.println(student);
//		   System.out.println(s2);
//	   }
//	   }
//   };
   Set<String> set = new HashSet<String>();    //to remove duplicates

   while(i.hasNext()) {
	   Student student = i.next();
	   set.add(student.getName());    // to remove duplicates
	   if(student.getMarks()>=60) {
		   student.setResult("Pass");
	   }
	   else {
		   student.setResult("Fail");

	   }
   };
   
   for(Student s:ast) {
	   System.out.println(s);
   }
   System.out.println("-------------------");
//   while(i.hasNext()) {
//	   Student student = i.next();
//	   if(student.getResult().equals("Pass")) {
//		   System.out.println(student);
//	   }
//	  
//   };
   for(Student s:ast) {
	   if(s.getResult()=="Pass")
	   System.out.println(s);
   }
   System.out.println("-------------------");
   
   // to remove duplicates
    for(String s:set) {
 	   System.out.println(s);
    }


   
   
	}

}
