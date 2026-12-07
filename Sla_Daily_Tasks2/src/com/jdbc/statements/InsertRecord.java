package com.jdbc.statements;

import java.sql.*;

public class InsertRecord {

	public static void main(String[] args) {
		
		String url = "jdbc:mysql://localhost:3306/Sla";
		String username = "root";
		String password = "2005";
		
		try {
			Connection con = DriverManager.getConnection(url,username,password);
			
			Statement st = con.createStatement();
			
			st.executeUpdate("insert into studentSla values(  1005,'vel',60,'madhurai')");
			
			System.out.println("record inserted successfully");
		}
		catch(Exception e){
			e.printStackTrace();
			
		}
		

	}

}
