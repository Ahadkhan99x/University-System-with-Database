package model;

public class StudentIDCard {
    private Student student;
    private boolean isActive;

    public StudentIDCard(Student student) {
        this.student = student;
        this.isActive = true;
    }

    public boolean checkAccess() {
        return isActive;
    }
}