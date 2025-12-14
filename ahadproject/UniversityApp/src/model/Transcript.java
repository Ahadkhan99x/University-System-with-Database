package model;
import java.util.HashMap;
import java.util.Map;

public class Transcript {
    private Student student;
    private Map<Course, String> grades = new HashMap<>();

    public Transcript(Student student) {
        this.student = student;
    }

    public void addGrade(Course course, String grade) {
        grades.put(course, grade);
    }

    public double calculateGPA() {
        // Simple mock calculation logic
        if (grades.isEmpty()) return 0.0;
        double total = 0;
        for (String g : grades.values()) {
            if (g.equals("A")) total += 4.0;
            else if (g.equals("B")) total += 3.0;
            else if (g.equals("C")) total += 2.0;
            else total += 1.0;
        }
        return total / grades.size();
    }
}