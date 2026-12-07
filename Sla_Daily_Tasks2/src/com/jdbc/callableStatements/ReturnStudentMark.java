package com.jdbc.callableStatements;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Scanner;

public class ReturnStudentMark {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/Sla";
        String username = "root";
        String password = "2005";

        try {

            Connection con = DriverManager.getConnection(url, username, password);

            Scanner sc = new Scanner(System.in);

            System.out.println("Enter the id:");
            int id = sc.nextInt();

            CallableStatement cs1 =
                    con.prepareCall("{call sp_returnStudentMark(?,?)}");

            // IN parameter
            cs1.setInt(1, id);

            // OUT parameter
            cs1.registerOutParameter(2, Types.INTEGER);

            // Execute procedure
            cs1.execute();

            // Retrieve OUT parameter
            int mark = cs1.getInt(2);

            System.out.println("Student Mark: " + mark);

            System.out.println("Record retrieved successfully using SP");

            cs1.close();
            con.close();
            sc.close();

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }
}