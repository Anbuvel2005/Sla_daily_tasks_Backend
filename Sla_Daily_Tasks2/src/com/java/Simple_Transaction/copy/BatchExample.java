package com.java.Simple_Transaction.copy;
import java.sql.*;

public class BatchExample {

    public static void main(String[] args) throws Exception {

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/Sla", "root", "2005");

        String sql = "INSERT INTO student VALUES (?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        for (int i = 1; i <= 5; i++) {

            ps.setInt(1, i + 10);
            ps.setString(2, "Student" + i);
            ps.setInt(3, 80 + i);
            ps.setString(4, "Chennai");

            ps.addBatch();
        }

        ps.executeBatch();

        System.out.println("Five records inserted successfully");

        con.close();
    }
}