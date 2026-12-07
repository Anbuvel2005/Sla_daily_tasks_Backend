package com.java.Simple_Transaction.copy;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

import java.sql.*;

public class CommitExample {

    public static void main(String[] args) throws Exception {

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/Sla", "root", "2005");

        con.setAutoCommit(false);

        String sql = "INSERT INTO studentSla VALUES (?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, 1);
        ps.setString(2, "Arun");
        ps.setInt(3, 90);
        ps.setString(4, "Chennai");
        ps.executeUpdate();

        ps.setInt(1, 2);
        ps.setString(2, "Ravi");
        ps.setInt(3, 85);
        ps.setString(4, "Madurai");
        ps.executeUpdate();

        con.commit();

        System.out.println("Two records inserted successfully");

        con.close();
    }
}