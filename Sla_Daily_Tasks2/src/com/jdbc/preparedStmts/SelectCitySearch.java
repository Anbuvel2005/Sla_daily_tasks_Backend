package com.jdbc.preparedStmts;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class SelectCitySearch {

	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/Sla";
		String username = "root";
		String password = "2005";
		
		try {
			Connection con = DriverManager.getConnection(url,username,password);
			
			Scanner sc = new Scanner(System.in);
			
			
			System.out.println("Enter the city: ");
			String city = sc.nextLine();
			
			
			
			
			
			
			
			
			String sql = "select * from studentSla where city = (?)";
			
			PreparedStatement ps = con.prepareStatement(sql);
			
			
			ps.setString(1, city);
			
			ResultSet res = ps.executeQuery();
			
			if(res.next()) {
				System.out.println(res.getInt("id")+" "+res.getString("name") +" "+res.getInt("mark")+" "+res.getString("city"));
			}
			else {
				System.out.println("student not found");
			}
			
			System.out.println("one record updated successfully");
			
			ps.close();
			}
		
		catch(Exception e) {
			e.printStackTrace();
		}


	}

}
