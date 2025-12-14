package model;

import java.util.ArrayList;
import java.util.List;

// NOTE: No imports for Professor, Student, Syllabus needed!

public class Course {
    private String code;
    private String title;
    private int creditHours;
    private Professor professor;
    private List<Student> students = new ArrayList<>();
    private Syllabus syllabus; 

    public Course(String code, String title, int creditHours) {
        this.code = code;
        this.title = title;
        this.creditHours = creditHours;
    }

    public void setSyllabus(Syllabus syllabus) {
        this.syllabus = syllabus;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public boolean addStudent(Student s) {
        if (students.size() < 30) {
            students.add(s);
            return true;
        }
        return false;
    }

    public void removeStudent(Student s) {
        students.remove(s);
    }

    public String getCode() { return code; }
    public String getTitle() { return title; }
    public int getCreditHours() { return creditHours; }
}