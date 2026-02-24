package com.app;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class JDBC_DDLOperation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // step1 : load or register a driver
		try {
		   Class.forName("com.mysql.cj.jdbc.Driver");
		   System.out.println("Driver load successfully...!");
		// step 2 : create connection object
		   Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306","root","Patil@123");
		   System.out.println("Connection created successfully....");
		// step 3 : create traveler(Statement object)
		   Statement stmt = con.createStatement();
		   System.out.println("Statement object created");
		 // step 4 : write sql query
		   String sql = "create database sdaxt";
		 // step 5 : execute query
		   boolean flag = stmt.execute(sql);
		   System.out.println("database created successfully...."+flag);
		 // step 6 : release resources 
		   stmt.close();
		   con.close();
		   System.out.println("resource is release successfully");
		   
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}

}
