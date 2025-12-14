package model;  // 

public interface Enrollable {
    void enrollInCourse(Course course);
    void dropCourse(Course course);
    void viewSchedule();
}