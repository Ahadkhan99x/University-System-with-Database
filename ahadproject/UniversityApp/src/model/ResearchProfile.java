package model;

import java.util.ArrayList;
import java.util.List;

public class ResearchProfile {
    private Faculty faculty;
    private List<String> projects = new ArrayList<>();
    private List<String> publications = new ArrayList<>();

    public ResearchProfile(Faculty faculty) {
        this.faculty = faculty;
    }

    public void addProject(String topic) {
        projects.add(topic);
    }

    public void addPublication(String title) {
        publications.add(title);
    }
}