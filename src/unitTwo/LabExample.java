package unitTwo;

import java.util.Scanner;

public class LabExample {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);

        int num1;
        int num2;
        int num3;

        System.out.println("Enter 3 numbers:");

        num1 = scnr.nextInt();
        num2 = scnr.nextInt();
        num3 = scnr.nextInt();

        int smallest;
        int middle;
        int largest;

        // Find smallest
        if (num1 <= num2 && num1 <= num3) {
            smallest = num1;
        } else if (num2 <= num1 && num2 <= num3) {
            smallest = num2;
        } else {
            smallest = num3;
        }

        // Find largest
        if (num1 >= num2 && num1 >= num3) {
            largest = num1;
        } else if (num2 >= num1 && num2 >= num3) {
            largest = num2;
        } else {
            largest = num3;
        }

        // Middle is the leftover number
        middle = num1 + num2 + num3 - smallest - largest;

        System.out.println("Sorted numbers:");
        System.out.println(smallest + " " + middle + " " + largest);
    }
}