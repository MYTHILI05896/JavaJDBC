package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class EmployeeDB {

    public static void main(String[] args) {

        try {

            Connection conn = DBConnection.getConnection();

            String sql =
                "INSERT INTO employee(first_name, last_name, email, salary) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, "Robert");
            ps.setString(2, "King");
            ps.setString(3, "robert@example.com");
            ps.setDouble(4, 75000.00);

            int rows = ps.executeUpdate();

            System.out.println(rows + " record inserted successfully!");

            ps.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}