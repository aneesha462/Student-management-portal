package com.student.portal;

public class TestInsert {
    public static void main(String[] args) {
        Student s = new Student("Aditya", "aditya@example.com", "Engineering");
        StudentDAO dao = new StudentDAO();

        if (dao.addStudent(s))
            System.out.println("✅ Student added successfully!");
        else
            System.out.println("❌ Failed to add student.");
    }
}
