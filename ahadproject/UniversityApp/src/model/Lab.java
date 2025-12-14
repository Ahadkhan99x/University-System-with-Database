package model;
// File: Lab.java
public class Lab {
    private String labName;
    private int capacity;

    public Lab(String labName, int capacity) {
        this.labName = labName;
        this.capacity = capacity;
    }

    public String getLabName() {
        return labName;
    }

    public int getCapacity() {
        return capacity;
    }
}
