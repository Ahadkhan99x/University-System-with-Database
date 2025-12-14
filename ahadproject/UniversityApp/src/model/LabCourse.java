package model;

public class LabCourse extends Course {

    public LabCourse(String code, String title, int creditHours) {
        super(code, title, creditHours);
    }

    public double calculateFinalGrade(Student student) {
        return 90.0;
    }
}