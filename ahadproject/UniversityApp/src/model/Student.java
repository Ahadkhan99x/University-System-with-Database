package model;

import java.util.ArrayList;
import java.util.List;

public abstract class Student extends Person implements Enrollable, Payable {
    private double gpa;                     
    private String programLevel;           
    private Transcript transcript;         
    private EnrollmentRecord enrollmentRecord; 
    private List<Course> enrolledCourses = new ArrayList<>();
    private Faculty advisor;               
    private FinancialAccount account;      
    private StudentIDCard idCard;          

    public Student(String name, String email, String phone, String programLevel) {
        super(name, email, phone);
        this.programLevel = programLevel;
        this.transcript = new Transcript(this);
        this.enrollmentRecord = new EnrollmentRecord(this);
        this.account = new FinancialAccount(this);
        this.idCard = new StudentIDCard(this);
    }

    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }
    public String getProgramLevel() { return programLevel; }

    public Transcript getTranscript() { return transcript; }
    public EnrollmentRecord getEnrollmentRecord() { return enrollmentRecord; }
    public List<Course> getEnrolledCourses() { return enrolledCourses; }
    public String getId() { return super.getId(); } // Uses Person's ID

    public void updateGrade(Course course, String letterGrade) {
        transcript.addGrade(course, letterGrade);
        calculateGPA();
    }

    public void calculateGPA() {
        this.gpa = transcript.calculateGPA();
    }

    @Override
    public void displayDashboard() {
        System.out.println("Student Dashboard: " + getName() + " | GPA: " + gpa);
    }

    // NOTE: Removed @Override from accessLibrary (Person doesn't have it)
    public void accessLibrary() {
        System.out.println(getRole() + " can borrow up to 5 books.");
    }

    // NOTE: Removed @Override from calculateWorkload (Enrollable doesn't have it)
    public int calculateWorkload() {
        int totalCredits = 0;
        for (Course c : enrolledCourses) {
            totalCredits += c.getCreditHours();
        }
        return totalCredits;
    }

    @Override
    public void enrollInCourse(Course course) {
        if (course.addStudent(this)) {
            enrolledCourses.add(course);
            enrollmentRecord.addCourse(course);
            System.out.println(getName() + " enrolled in " + course.getCode());
        } else {
            System.out.println("Could not enroll in " + course.getCode());
        }
    }

    @Override
    public void dropCourse(Course course) {
        if (enrolledCourses.remove(course)) {
            course.removeStudent(this);
            enrollmentRecord.removeCourse(course);
            System.out.println(getName() + " dropped " + course.getCode());
        }
    }

    @Override
    public void viewSchedule() {
        System.out.println("Schedule for " + getName() + ":");
        for (Course c : enrolledCourses) {
            System.out.println(" - " + c.getCode() + " " + c.getTitle());
        }
    }

    @Override
    public void processPayment(double amount) {
        account.addTransaction("TUITION_PAYMENT", -amount);
        System.out.println("Student " + getName() + " paid " + amount);
    }

    @Override
    public String generateInvoice() {
        return "Invoice for student " + getName() + " | Outstanding: " + account.getBalance();
    }

    @Override
    public String getFinancialSummary() {
        return account.getSummary();
    }

    @Override
    public double calculatePayments() {
        double baseFeePerCourse = 50000; 
        return enrolledCourses.size() * baseFeePerCourse;
    }

    @Override
    public void register() {
        System.out.println("Student " + getName() + " registered in system.");
    }

    @Override
    public boolean login(String email, String password) {
        return getEmail().equals(email);
    }

    @Override
    public String getPermissions() {
        return "STUDENT_PORTAL, LIBRARY_PORTAL";
    }
}