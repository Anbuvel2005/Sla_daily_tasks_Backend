package com.jdbc.callableStatements;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class Insert_record {

	public static void main(String[] args) {
	
		

        String url = "jdbc:mysql://localhost:3306/Sla";
        String username = "root";
        String password = "2005";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            
            
            Scanner sc = new Scanner(System.in);
            
            System.out.println("Enter the id: ");
            int id = sc.nextInt();
            sc.nextLine();
            
            System.out.println("Enter the name: ");
            String name  = sc.nextLine();
            
            System.out.println("Enter the mark: ");
            int mark = sc.nextInt();
            sc.nextLine();
            
            System.out.println("Enter the city: ");
            
            String city = sc.nextLine();
            
            
            

            CallableStatement cs = con.prepareCall("{call sp_insertStudents(?,?,?,?)}");

            cs.setInt(1, id);
            cs.setString(2, name);
            cs.setInt(3, mark);
            cs.setString(4, city);

            cs.execute();

            System.out.println("Student inserted successfully using SP");

            cs.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

	}

}
