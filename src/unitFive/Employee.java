package unitFive;

public class Employee {
    private double salary;        // private: not accessible in subclass
    protected String name;        // protected: accessible in subclass
    public String department;     // public: accessible everywhere

    public Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    // Public accessor for private field
    public double getSalary() {
        return salary;
    }

    // Protected helper method
    protected void printBaseInfo() {
        System.out.println(name + " works in " + department);
    }
}
