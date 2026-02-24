package com.app;

import java.util.ArrayList;
import java.util.List;

public class EmployeeList {

	public static    List<Employee> getList() {
		// TODO Auto-generated method stub
    List<Employee> al = new ArrayList<Employee>();
    Employee e1= new Employee(101,"Sumit","Male",130000,2025,"Java Full Stack Developer",35);
    Employee e2= new Employee(102,"Tanmay","Male",40000,2024,"DevOps Engineer",40);
    Employee e3= new Employee(103,"Priyant","Male",50000,2023,"Hiring Recruiter",45);
    Employee e4= new Employee(104,"Rahul","Male",60000,2022,"Python Developer",50);
    Employee e5= new Employee(105,"Prathmesh","Male",70000,2021,"Software Associate",25);
    Employee e6= new Employee(106,"Shravani","Female",30000,2019,"Senior Software Associate",30);
    Employee e7= new Employee(107,"Priya","Female",90000,2018,"Java Full Stack Developer",22);
    Employee e8= new Employee(108,"Janhavi","Female",100000,2017,"DevOps Engineer",23);
    Employee e9= new Employee(109,"Snehal","Female",110000,2017,"Hiring Recruiter",32);
    Employee e10= new Employee(110,"Vaishnavi","Female",120000,2025,"Python Developer",34);
    Employee e11= new Employee(111,"Nikita","Female",130000,2016,"Software Associate",44);
    Employee e12= new Employee(112,"Durga","Female",140000,2015,"Senior Software Associate",35);
    Employee e13= new Employee(113,"Sakshi","Female",150000,2013,"Java Full Stack Developer",35);
    Employee e14= new Employee(114,"Sahil","Male",160000,2023,"Java Full Stack Developer",54);
    Employee e15= new Employee(115,"Saloni","Female",170000,2025,"Software Associate",40);
    Employee e16= new Employee(116,"Akansha","Female",180000,2024,"Java Full Stack Developer",28);
    al.add(e1);
    al.add(e2);
    al.add(e3);
    al.add(e4);
    al.add(e5);
    al.add(e6);
    al.add(e7);
    al.add(e8);
    al.add(e9);
    al.add(e10);
    al.add(e11);
    al.add(e12);
    al.add(e13);
    al.add(e14);
    al.add(e15);
    al.add(e16);
    return al;


    
    
	}

}
