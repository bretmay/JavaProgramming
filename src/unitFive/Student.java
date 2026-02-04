package unitFive;

public class Student {
    // Private fields
    private String name;
    private int id;
    private double gpa = 0.0;   // inline initialization
    private boolean active = true; // inline initialization

    // Constructor with required fields
    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // Constructor with optional GPA
    public Student(String name, int id, double gpa) {
        this.name = name;
        this.id = id;
        setGpa(gpa);   // uses mutator for validation
    }

    // Accessor
    public double getGpa() {
        return gpa;
    }

    // Mutator with validation
    public void setGpa(double gpa) {
        if (isValidGpa(gpa)) {
            this.gpa = gpa;
        }
    }

    // Private helper
    private boolean isValidGpa(double gpa) {
        return gpa >= 0.0 && gpa <= 4.0;
    }

    // Behavior method
    public void printInfo() {
        System.out.println(name + " (ID: " + id + ") GPA: " + gpa);
    }

    public boolean isActive() {
    return active;
    }

    public void deactivate() {
    active = false;
    }

}
