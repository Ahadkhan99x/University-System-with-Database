package model;

public class RegularCourse extends Course {

    public RegularCourse(String code, String title, int creditHours) {
        super(code, title, creditHours);
    }

    public double calculateFinalGrade(Student student) {
        return 85.0; // dummy logic
    }
}