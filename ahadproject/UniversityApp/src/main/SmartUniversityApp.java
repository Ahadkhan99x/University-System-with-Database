package main;

import dao.*;
import model.*;
import java.util.Scanner;
import java.util.UUID;

public class SmartUniversityApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Initialize all DAOs
        StudentDAO studentDAO = new StudentDAO(); 
        CourseDAO courseDAO = new CourseDAO();
        FacultyDAO facultyDAO = new FacultyDAO();
        LibraryDAO libraryDAO = new LibraryDAO();
        EnrollmentDAO enrollmentDAO = new EnrollmentDAO();
        PaymentDAO paymentDAO = new PaymentDAO(); // Final DAO

        boolean running = true;

        while (running) {
            System.out.println("\n=================================");
            System.out.println("   SMART UNIVERSITY SYSTEM       ");
            System.out.println("=================================");
            System.out.println("1. Manage Students");
            System.out.println("2. Manage Courses");
            System.out.println("3. Manage Faculty");
            System.out.println("4. Library System");
            System.out.println("5. Enrollment & Grading");
            System.out.println("6. Finance Module"); // New!
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int mainChoice = scanner.nextInt();
            scanner.nextLine(); 

            switch (mainChoice) {
                case 1: // STUDENT
                    System.out.println("\n--- Student Menu ---");
                    System.out.println("1. Add Student");
                    System.out.println("2. View Students");
                    System.out.println("3. Delete Student");
                    int sChoice = scanner.nextInt(); scanner.nextLine();
                    if (sChoice == 1) {
                        System.out.print("Name: "); String name = scanner.nextLine();
                        System.out.print("Email: "); String email = scanner.nextLine();
                        System.out.print("Phone: "); String phone = scanner.nextLine();
                        String id = UUID.randomUUID().toString().substring(0, 8);
                        UndergraduateStudent s = new UndergraduateStudent(name, email, phone);
                        s.setId(id); s.setGpa(0.0);
                        studentDAO.addStudent(s);
                    } else if (sChoice == 2) studentDAO.viewAllStudents();
                    else if (sChoice == 3) {
                        System.out.print("ID to delete: "); studentDAO.deleteStudent(scanner.nextLine());
                    }
                    break;

                case 2: // COURSE
                    System.out.println("\n--- Course Menu ---");
                    System.out.println("1. Add Course");
                    System.out.println("2. View Courses");
                    int cChoice = scanner.nextInt(); scanner.nextLine();
                    if (cChoice == 1) {
                        System.out.print("Code: "); String code = scanner.nextLine();
                        System.out.print("Title: "); String title = scanner.nextLine();
                        System.out.print("Credits: "); int cr = scanner.nextInt();
                        courseDAO.addCourse(new RegularCourse(code, title, cr));
                    } else if (cChoice == 2) courseDAO.viewAllCourses();
                    break;

                case 3: // FACULTY
                    System.out.println("\n--- Faculty Menu ---");
                    System.out.println("1. Hire Professor");
                    System.out.println("2. View Faculty");
                    int fChoice = scanner.nextInt(); scanner.nextLine();
                    if (fChoice == 1) {
                        System.out.print("Name: "); String name = scanner.nextLine();
                        System.out.print("Email: "); String email = scanner.nextLine();
                        System.out.print("Salary: "); double salary = scanner.nextDouble();
                        Professor p = new Professor(name, email, "N/A", salary);
                        p.setId(UUID.randomUUID().toString().substring(0, 8));
                        facultyDAO.addFaculty(p);
                    } else if (fChoice == 2) facultyDAO.viewAllFaculty();
                    break;

                case 4: // LIBRARY
                    System.out.println("\n--- Library Menu ---");
                    System.out.println("1. Add Book");
                    System.out.println("2. Borrow Book");
                    System.out.println("3. View Catalog");
                    int lChoice = scanner.nextInt(); scanner.nextLine();
                    if (lChoice == 1) {
                        System.out.print("ISBN: "); String isbn = scanner.nextLine();
                        System.out.print("Title: "); String title = scanner.nextLine();
                        System.out.print("Author: "); String author = scanner.nextLine();
                        libraryDAO.addBook(isbn, title, author);
                    } else if (lChoice == 2) {
                        System.out.print("Student ID: "); String sid = scanner.nextLine();
                        System.out.print("Book ISBN: "); String isbn = scanner.nextLine();
                        libraryDAO.borrowBook(sid, isbn);
                    } else if (lChoice == 3) libraryDAO.viewLibrary();
                    break;

                case 5: // ENROLLMENT
                    System.out.println("\n--- Enrollment & Grading ---");
                    System.out.println("1. Enroll Student");
                    System.out.println("2. View Schedule");
                    System.out.println("3. Assign Grade");
                    System.out.println("4. Drop Course");
                    int eChoice = scanner.nextInt(); scanner.nextLine();
                    if (eChoice == 1) {
                        System.out.print("Student ID: "); String sid = scanner.nextLine();
                        System.out.print("Course Code: "); String code = scanner.nextLine();
                        enrollmentDAO.enroll(sid, code);
                    } else if (eChoice == 2) {
                        System.out.print("Student ID: "); enrollmentDAO.viewStudentSchedule(scanner.nextLine());
                    } else if (eChoice == 3) {
                        System.out.print("Student ID: "); String sid = scanner.nextLine();
                        System.out.print("Course Code: "); String code = scanner.nextLine();
                        System.out.print("Grade: "); String grade = scanner.nextLine();
                        enrollmentDAO.assignGrade(sid, code, grade);
                    } else if (eChoice == 4) {
                        System.out.print("Student ID: "); String sid = scanner.nextLine();
                        System.out.print("Course Code: "); String code = scanner.nextLine();
                        enrollmentDAO.dropCourse(sid, code);
                    }
                    break;
                
                case 6: // FINANCE (New!)
                    System.out.println("\n--- Finance Menu ---");
                    System.out.println("1. Pay Tuition");
                    System.out.println("2. View Payment History");
                    int payChoice = scanner.nextInt(); scanner.nextLine();
                    if (payChoice == 1) {
                        System.out.print("Student ID: "); String sid = scanner.nextLine();
                        System.out.print("Amount: "); double amt = scanner.nextDouble(); scanner.nextLine();
                        System.out.print("Description (e.g. Fall Tuition): "); String desc = scanner.nextLine();
                        paymentDAO.makePayment(sid, amt, desc);
                    } else if (payChoice == 2) {
                        System.out.print("Student ID: "); String sid = scanner.nextLine();
                        paymentDAO.viewPaymentHistory(sid);
                    }
                    break;

                case 7:
                    running = false;
                    System.out.println("Exiting...");
                    break;
            }
        }
        scanner.close();
    }
}