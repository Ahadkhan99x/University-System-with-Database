package model;

// NOTE: No import needed for OfficeRoom!

public class FacilityManager extends Staff {
    
    public FacilityManager(String name, String email, String phone, double salary) {
        super(name, email, phone, "Facility Manager", salary);
    }

    public void assignRoom(Faculty faculty, OfficeRoom room) {
        System.out.println("Assigned room " + room.getRoomNumber() + " to " + faculty.getName());
    }

    @Override
    public String getRole() {
        return "Facility Manager";
    }
}