package com.jdbc.preparedStmts;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;

public class insertRecord {

	public static void main(String[] args) {
		//Accept student ID, name, mark and city using Scanner and insert the record.
		
		
		String url = "jdbc:mysql://localhost:3306/Sla";
		String username = "root";
		String password = "2005";
		
		try {
			Connection con = DriverManager.getConnection(url,username,password);
			
			Scanner sc = new Scanner(System.in);
			
			
			System.out.println("Enter the id: ");
			int id = sc.nextInt();
			sc.nextLine();
			
			System.out.println("Enter the name: ");
			String name = sc.nextLine();
			
			
			System.out.println("Enter the mark: ");
			int mark = sc.nextInt();
			sc.nextLine();
			
			System.out.println("Enter the city: ");
			String city = sc.nextLine();
			
			
			String sql = "Insert into studentSla values (?,?,?,?)";
			
			PreparedStatement ps = con.prepareStatement(sql);
			
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setInt(3, mark);
			ps.setString(4, city);
			
			ps.executeUpdate();
			
			System.out.println("one row inserted successfully");
			
			ps.close();

	}catch(Exception e) {
		e.printStackTrace();
	}

}
}
