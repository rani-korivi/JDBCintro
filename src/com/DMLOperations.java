package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DMLOperations {
   

   public static void main (String[] args) throws ClassNotFoundException, SQLException {
	   //Register a driver
	   System.out.println("Starting to Register a Driver");
	   Class.forName("com.mysql.cj.jdbc.Driver");
	   System.out.println("Driver registered");
	   //Establish connection
	   String url="jdbc:mysql://localhost:3306/lms";
	   String username="root";
	   String password="Rani@123";
	  Connection connection= DriverManager.getConnection(url,username,password);
	System.out.println("connection Established...");
	//prepare a query
	String insertquery="insert into students(id,name,marks) values (1,'Riya',98)";
	//create a statement 
	Statement statement=connection.createStatement();
	//execute statement
	statement.executeUpdate(insertquery);
	System.out.println("Inserted Data...");
	//close the resources
	connection.close();
	statement.close();
   }

}
