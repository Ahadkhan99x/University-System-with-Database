package model;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentRecord {
    private Student student;
    private List<Course> history = new ArrayList<>();

    public EnrollmentRecord(Student student) {
        this.student = student;
    }

    public void addCourse(Course course) {
        history.add(course);
    }

    public void removeCourse(Course course) {
        history.remove(course);
    }
}