package com.java.Simple_Transaction.copy;

import java.sql.*;

public class SavepointExample {

    public static void main(String[] args) throws Exception {

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/Sla", "root", "2005");

        con.setAutoCommit(false);

        String sql = "INSERT INTO student VALUES (?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, 4);
        ps.setString(2, "Arun");
        ps.setInt(3, 90);
        ps.setString(4, "Chennai");
        ps.executeUpdate();

      
        Savepoint sp = con.setSavepoint();

        
        ps.setInt(1, 5);
        ps.setString(2, "Ravi");
        ps.setInt(3, 85);
        ps.setString(4, "Madurai");
        ps.executeUpdate();

      
        ps.setInt(1, 6);
        ps.setString(2, "Kumar");
        ps.setInt(3, 80);
        ps.setString(4, "Salem");
        ps.executeUpdate();

        con.rollback(sp);

        con.commit();

        System.out.println("Rolled back to savepoint");

        con.close();
    }
}