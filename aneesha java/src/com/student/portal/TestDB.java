package com.student.portal;
import java.sql.Connection;
import java.sql.DriverManager;

public class TestDB {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_portal",
                "root", "Sahasra@12"
            );
            System.out.println("✅ Connected to MySQL!");
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
