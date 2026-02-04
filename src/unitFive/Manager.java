package unitFive;

public class Manager extends Employee {
    private int teamSize;

    public Manager(String name, String department, double salary, int teamSize) {
        super(name, department, salary);
        this.teamSize = teamSize;
    }

    public void printDetails() {
        printBaseInfo();  // protected method inherited
        System.out.println("Manages a team of " + teamSize);
        System.out.println("Salary: " + getSalary());  // access private via getter
    }
}
