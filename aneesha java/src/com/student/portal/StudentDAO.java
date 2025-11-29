package com.student.portal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // Add a new student
    public boolean addStudent(Student student) {
        boolean status = false;
        try {
            Connection con = DBConnect.getConnection();
            String sql = "INSERT INTO students(name, email, course) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getCourse());
            int rows = ps.executeUpdate();
            if (rows > 0) status = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    // Get all students
    public List<Student> getAllStudents() {
        List<Student> studentList = new ArrayList<>();
        try {
            Connection con = DBConnect.getConnection();
            String sql = "SELECT * FROM students";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                String course = rs.getString("course");
                studentList.add(new Student(id, name, email, course));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return studentList;
    }
    
    // Get a single student by ID
    public Student getStudentById(int id) {
        Student student = null;
        try {
            Connection con = DBConnect.getConnection();
            String sql = "SELECT * FROM students WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String name = rs.getString("name");
                String email = rs.getString("email");
                String course = rs.getString("course");
                student = new Student(id, name, email, course);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return student;
    }


    // Update a student
    public boolean updateStudent(Student student) {
        boolean status = false;
        try {
            Connection con = DBConnect.getConnection();
            String sql = "UPDATE students SET name = ?, email = ?, course = ? WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getCourse());
            ps.setInt(4, student.getId());
            int rows = ps.executeUpdate();
            if (rows > 0) status = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    // Delete a student
    public boolean deleteStudent(int id) {
        boolean status = false;
        try {
            Connection con = DBConnect.getConnection();
            String sql = "DELETE FROM students WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) status = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    // Clear all student data
    public boolean clearAllData() {
        boolean status = false;
        try {
            Connection con = DBConnect.getConnection();
            String sql = "TRUNCATE TABLE students";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.executeUpdate();
            status = true; // TRUNCATE doesn't return a row count, so we assume success if no exception is thrown
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}