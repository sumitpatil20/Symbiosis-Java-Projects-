package com.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

	public class JDBC_DQL_Operations{

		public static void main(String[] args) {
			// TODO Auto-generated method stub
	        try {
	        	Class.forName("com.mysql.cj.jdbc.Driver");
	        	System.out.println("Driver load successfully.......");
	        	
	        	Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/sdaxt","root","Patil@123");
	        	System.out.println("Connection created successfully");
	        	
	        	Statement stmt = con.createStatement();
	        	System.out.println("Statement object created");
	        	
	        	String sql="select * from Employee";
	        	
	        	ResultSet rs = stmt.executeQuery(sql);
	        	System.out.println("emp_id\t emp_name \t emp_sal \t emp_mobile");
	        	System.out.println("-------------------------------------------");
	        	while(rs.next()) {
	        		System.out.println(rs.getInt(1)+"\t"+rs.getString(2)+"\t"+rs.getFloat(3)+"\t"+rs.getLong(4));
	        	}
	        	
	        	stmt.close();
	        	con.close();
	        	System.out.println("Resource is released successfully");
	        	
	        }
	        catch(Exception e){
	        	e.printStackTrace();
	        }
		}

	}






