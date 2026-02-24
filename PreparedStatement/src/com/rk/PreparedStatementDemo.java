package com.rk;

import java.util.Scanner;
import java.sql.*;
//Prepared statement is a child interface of Statement
public class PreparedStatementDemo {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
     Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/sdaxt2","root","Patil@123");
     String sql = "insert into student(s_id,s_name,s_marks,s_mobile)values(?,?,?,?)";
     PreparedStatement psmt = con.prepareStatement(sql);
     Scanner sn = new Scanner(System.in);
     System.out.println("Enter your id");
     int id = sn.nextInt();
     System.out.println("Enter your name");
     String name = sn.next();
     System.out.println("Enter your marks");
     float marks= sn.nextFloat();
     System.out.println("Enter your mobile");
     long mobile = sn.nextLong();
     psmt.setInt(1,id);
     psmt.setString(2,name);
     psmt.setFloat(3,marks);
     psmt.setLong(4,mobile);
     int row = psmt.executeUpdate();
     System.out.println(row+" Row inserted...");
     sn.close();
	}

}
