package com.app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Set;

public class LadkiSisterYojnaApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	ArrayList<LadkiSister> as = new ArrayList<LadkiSister>();
    LadkiSister s1 = new LadkiSister(101,"Vaishnavi",22,"Erandol",100000,97542019);
    LadkiSister s2 = new LadkiSister(102,"Priya",21,"Daund",150000,98542020);
    LadkiSister s3 = new LadkiSister(103,"Nikita",20,"Wagholi",200000,99542021);
    LadkiSister s4 = new LadkiSister(104,"Shravani",23,"Katraj",300000,90542022);
    LadkiSister s5 = new LadkiSister(105,"Sakshi",24,"Snihagad Campus",510000,91542023);
    LadkiSister s6 = new LadkiSister(106,"Durga",19,"Pune",250000,92542024);
    as.add(s1);
    as.add(s2);
    as.add(s3);
    as.add(s4);
    as.add(s5);
    as.add(s6);
    //Print all benefeciaries one by one
    for(LadkiSister s: as) {
 	   System.out.println(s);
    }
    
    //Print all names one by one 
    Iterator<LadkiSister> i = as.iterator();
    while(i.hasNext()) {
	   LadkiSister sister =(LadkiSister)i.next();
	   if(sister.getName()!=null) {
		   System.out.println(sister.getName());
	   }
    };

    // Remove a girl whose income is greater than 500000
     for(LadkiSister s: as) {
    	 if(s.getIncome() > 500000) {
   		   as.remove(s);
   		   System.out.println("Removed Sister : "+s);
   	   }      
      }
     for(LadkiSister s: as) {
   	   System.out.println(s);
      }
     
     //Program to check whether particular id exists in a program or not 
     for(LadkiSister s: as) {
    	 if((s.getId() >= 101) && (s.getId()<= 107)) {
    		 System.out.println(s.getId());
    	   } 
    	 else {
    		 System.out.println("invalid id ");
    	 }
     }
     
     //Add Beneficiary name and Print in Alphabetical order 
     LadkiSister s7 = new LadkiSister(107,"Shravani",23,"Katraj",300000,90542022);
     as.add(s7);
     
     Collections.sort(as, (a, b) -> a.getName().compareToIgnoreCase(b.getName()));

     for (LadkiSister s : as) {
         System.out.println(s.getName());
     }
      System.out.println("-------------------------");
     //to remove duplicates name from list 
     Set<String> set = new HashSet<String>();
     while(i.hasNext()) {
  	   LadkiSister sister =(LadkiSister)i.next();
       set.add(sister.getName()); 	   
      };
     for(String s:set) {
   	   System.out.println(s);
      }
	}

}
