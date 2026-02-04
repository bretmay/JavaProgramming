package unitFive;

public class Vehicle {
    protected String brand;     // inherited by subclasses
    protected int year;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public void start() {
        System.out.println("The vehicle is starting...");
    }

    public void stop() {
        System.out.println("The vehicle is stopping...");
    }
}
