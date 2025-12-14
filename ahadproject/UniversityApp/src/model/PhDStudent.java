package model;

public class PhDStudent extends Student implements Researchable {

    public PhDStudent(String name, String email, String phone) {
        super(name, email, phone, "PhD");
    }

    @Override
    public String getRole() {
        return "PhD Student";
    }

    @Override
    public void accessLibrary() {
        System.out.println("PhD student can borrow 10 books with extended period.");
    }

    // Researchable
    @Override
    public void conductResearch(String topic) {
        System.out.println(getName() + " is researching: " + topic);
    }
}