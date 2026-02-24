package com.rk;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class BatchProcessTest {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
	     Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/sdaxt2","root","Patil@123");
	     Statement st = con.createStatement();
	     con.setAutoCommit(false);
	    // st.addBatch("insert into student values (2,'Rahul',78.00,2345678)"+",(3,'Sumit',90.00,9476482)");

	    // st.addBatch("insert into employee values (101,'Sumit',200000)"+",(102,'Rugved',400000)");

	   //  st.addBatch("insert into course values (1001,'Java Full Stack',40000)"+",(1002,'Python Full Stack',60000)");


	     st.addBatch("update employee set e_name='Sumit' where e_id=101");	 
	     st.addBatch("update employee set e_name='Amit' where e_id=105");	 

	     st.addBatch("delete from course where c_id=1001");
	     
	     int result[] = st.executeBatch();
	     boolean flag = false;
	     for(int i =0;i<result.length;++i) {
	    	 if(result[i]==0) {
	    		 flag = true;
	    		 break;
	    	 }
	     }
	     if(flag==true) {
	    	 con.rollback();
	    	 System.out.println("Tx rollBack");
	     }
	     else {
	    	 con.commit();
	    	 System.out.println("Tx committed");
	     }
	     System.out.println("Success");
	     st.close();
	     con.close();

	}

}
