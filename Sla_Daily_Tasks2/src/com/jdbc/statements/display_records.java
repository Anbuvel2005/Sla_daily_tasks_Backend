package com.jdbc.statements;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class display_records {

	public static void main(String[] args) {
		
		String url = "jdbc:mysql://localhost:3306/Sla";
		String username = "root";
		String password = "2005";
		
		try {
			Connection con = DriverManager.getConnection(url,username,password);
			
			Statement st = con.createStatement();
			
			
			ResultSet res = st.executeQuery("select * from studentSla");
			
			while(res.next()) {
				System.out.println(res.getInt("id")+" "+res.getString("name") +" "+res.getInt("mark")+" "+res.getString("city"));
			}
			
			con.close();
		}
		catch(Exception e){
			e.printStackTrace();
			
		}

	}

}
