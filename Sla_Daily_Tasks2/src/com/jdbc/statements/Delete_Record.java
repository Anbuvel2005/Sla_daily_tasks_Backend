package com.jdbc.statements;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Delete_Record {

	public static void main(String[] args) {
		
		
		String url = "jdbc:mysql://localhost:3306/Sla";
		String username = "root";
		String password = "2005";
		
		try {
			Connection con = DriverManager.getConnection(url,username,password);
			
			Statement st = con.createStatement();
			
			st.executeUpdate("delete from studentSla where id = 5");
			st.executeUpdate("delete from studentSla where id = 8");
		
			
			System.out.println("record deleted successfully");
		}
		catch(Exception e){
			e.printStackTrace();
			
		}
		

	}

}
