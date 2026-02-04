package unitFive;

public class Car extends Vehicle {
    private int doors;

    public Car(String brand, int year, int doors) {
        super(brand, year);   // call parent constructor
        this.doors = doors;
    }

    public void honk() {
        System.out.println(brand + " goes beep!");
    }

    public void printInfo() {
        System.out.println(year + " " + brand + " with " + doors + " doors");
    }
}
