package com.jdbc.statements;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class UpdateMark {

	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/Sla";
		String username = "root";
		String password = "2005";
		
		try {
			Connection con = DriverManager.getConnection(url,username,password);
			
			Statement st = con.createStatement();
			
			st.executeUpdate("update studentSla set mark = 95 where id=1002");
			
			System.out.println("record updated successfully");
		}
		catch(Exception e){
			e.printStackTrace();
			
		}

	}

}
