package com.jdbc.preparedStmts;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class DeleteRecord {

	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/Sla";
		String username = "root";
		String password = "2005";
		
		try {
			Connection con = DriverManager.getConnection(url,username,password);
			
			Scanner sc = new Scanner(System.in);
			
			
			System.out.println("Enter the id: ");
			int id = sc.nextInt();
			
			
			
			
			
			
			
			
			String sql = "delete from studentSla where id = (?)";
			
			PreparedStatement ps = con.prepareStatement(sql);
			
			
			ps.setInt(1, id);
			
			ps.executeUpdate();
			
			System.out.println("row deleted");
			
			
			
			ps.close();
			}
		
		catch(Exception e) {
			e.printStackTrace();
		}


	}

}
