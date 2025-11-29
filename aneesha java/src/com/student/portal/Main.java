package com.student.portal;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n--- Student Portal Menu ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Clear All Data");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    // Add Student
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter email: ");
                    String email = scanner.nextLine();
                    System.out.print("Enter course: ");
                    String course = scanner.nextLine();
                    if (dao.addStudent(new Student(name, email, course))) {
                        System.out.println("✅ Student added successfully!");
                    } else {
                        System.out.println("❌ Failed to add student.");
                    }
                    break;

                case 2:
                    // Display All Students
                    List<Student> students = dao.getAllStudents();
                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        System.out.println("\n--- All Students ---");
                        for (Student s : students) {
                            System.out.println(s);
                        }
                    }
                    break;

                case 3:
                    // Update Student
                    System.out.print("Enter student ID to update: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine(); // Consume newline

                    Student existingStudent = dao.getStudentById(updateId);
                    if (existingStudent == null) {
                        System.out.println("Student with ID " + updateId + " not found.");
                        break;
                    }
                    
                    System.out.print("Enter new name (current: " + existingStudent.getName() + "): ");
                    String newName = scanner.nextLine();
                    System.out.print("Enter new email (current: " + existingStudent.getEmail() + "): ");
                    String newEmail = scanner.nextLine();
                    System.out.print("Enter new course (current: " + existingStudent.getCourse() + "): ");
                    String newCourse = scanner.nextLine();
                    
                    existingStudent.setName(newName);
                    existingStudent.setEmail(newEmail);
                    existingStudent.setCourse(newCourse);

                    if (dao.updateStudent(existingStudent)) {
                        System.out.println("✅ Student updated successfully!");
                    } else {
                        System.out.println("❌ Failed to update student.");
                    }
                    break;

                case 4:
                    // Delete Student
                    System.out.print("Enter student ID to delete: ");
                    int deleteId = scanner.nextInt();
                    if (dao.deleteStudent(deleteId)) {
                        System.out.println("✅ Student deleted successfully!");
                    } else {
                        System.out.println("❌ Failed to delete student.");
                    }
                    break;
                
                case 5:
                    // Clear All Data
                    System.out.print("Are you sure you want to delete all student data? (yes/no): ");
                    String confirmation = scanner.nextLine();
                    if (confirmation.equalsIgnoreCase("yes")) {
                        if (dao.clearAllData()) {
                            System.out.println("✅ All student data has been cleared.");
                        } else {
                            System.out.println("❌ Failed to clear student data.");
                        }
                    } else {
                        System.out.println("Operation cancelled.");
                    }
                    break;


                case 6:
                    // Exit
                    System.out.println("Exiting...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}