package com.jdbc.callableStatements;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class Delete_Record {

	public static void main(String[] args) {
		
		

        String url = "jdbc:mysql://localhost:3306/Sla";
        String username = "root";
        String password = "2005";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            
            
            Scanner sc = new Scanner(System.in);
            
            System.out.println("Enter the id: ");
            int id = sc.nextInt();
      
           
            
            
            

            CallableStatement cs = con.prepareCall("{call sp_DeleteStudents(?)}");

            cs.setInt(1, id);
           

            cs.execute();

            System.out.println("record deleted successfully using SP");

            cs.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

	}

}
