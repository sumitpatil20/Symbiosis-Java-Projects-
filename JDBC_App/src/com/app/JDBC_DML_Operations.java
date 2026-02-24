
	package com.app;

	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.Statement;

	public class JDBC_DML_Operations{

		public static void main(String[] args) {
			// TODO Auto-generated method stub
	        try {
	        	Class.forName("com.mysql.cj.jdbc.Driver");
	        	System.out.println("Driver load successfully.......");
	        	
	        	Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/sdaxt","root","Patil@123");
	        	System.out.println("Connection created successfully");
	        	
	        	Statement stmt = con.createStatement();
	        	System.out.println("Statement object created");
	        	
	        	String sql="update Employee set emp_name='Nitin' where emp_name='Sunit'"; 
	        	
	        	int f = stmt.executeUpdate(sql);
	        	System.out.println("Row inserted"+f);
	        	boolean flag = stmt.execute(sql);
	        	System.out.println("table created successfully....."+flag);
	        	
	        	stmt.close();
	        	con.close();
	        	System.out.println("Resource is released successfully");
	        	
	        }
	        catch(Exception e){
	        	e.printStackTrace();
	        }
		}

	}


