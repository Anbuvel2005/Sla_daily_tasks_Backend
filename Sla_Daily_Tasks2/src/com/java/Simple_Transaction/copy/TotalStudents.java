package com.java.Simple_Transaction.copy;

import java.sql.*;

public class TotalStudents {

    public static void main(String[] args) throws Exception {

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/Sla", "root", "2005");

        String sql = "SELECT COUNT(*) FROM student";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        if (rs.next()) {
            System.out.println("Total Students: " + rs.getInt(1));
        }

        con.close();
    }
}
