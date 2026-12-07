package com.jdbc.preparedStmts;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Update_record {

	public static void main(String[] args) {
		

		String url = "jdbc:mysql://localhost:3306/Sla";
		String username = "root";
		String password = "2005";
		
		try {
			Connection con = DriverManager.getConnection(url,username,password);
			
			Scanner sc = new Scanner(System.in);
			
			
			System.out.println("Enter the id: ");
			int id = sc.nextInt();
			
			
			System.out.println("Enter the mark: ");
			int Newmark = sc.nextInt();
			
			
			
			
			
			String sql = "update studentSla set mark = ? where id = ?";
			
			PreparedStatement ps = con.prepareStatement(sql);
			
			ps.setInt(1, Newmark);
			ps.setInt(2, id);
			
			
			
			
			ps.executeUpdate();
			
			System.out.println("one record updated successfully");
			
			ps.close();


	}
		
		catch(Exception e) {
			e.printStackTrace();
		}

}
}
