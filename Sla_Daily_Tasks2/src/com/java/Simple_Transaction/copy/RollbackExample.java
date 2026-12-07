package com.java.Simple_Transaction.copy;

import java.sql.*;

public class RollbackExample {

    public static void main(String[] args) throws Exception {

    	String url = "jdbc:mysql://localhost:3306/Sla";
    	String username = "root";
    	String password = "2005";

    	Connection con = DriverManager.getConnection(url, username, password);

        con.setAutoCommit(false);

        String sql = "INSERT INTO studentSla VALUES (?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, 3);
        ps.setString(2, "Kumar");
        ps.setInt(3, 75);
        ps.setString(4, "Chennai");

        ps.executeUpdate();

        con.rollback();

        System.out.println("Transaction rolled back");

        con.close();
    }
}