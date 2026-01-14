package unitTwo;

import java.util.Scanner;

public class LabExample2 {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);

        int totalInches;
        int numYards;
        int numFeet;
        int numInches;

        System.out.println("Enter a measurement in inches:");

        totalInches = scnr.nextInt();

        if (totalInches <= 0) {
            System.out.println("No measurement");
        }

        // 1 yard = 36 inches
        numYards = totalInches / 36;
        totalInches = totalInches - (numYards * 36);

        // 1 foot = 12 inches
        numFeet = totalInches / 12;
        totalInches = totalInches - (numFeet * 12);

        // Remaining inches
        numInches = totalInches;

        if (numYards > 0) {
            System.out.print(numYards);
            if (numYards == 1) {
                System.out.println(" Yard");
            } else {
                System.out.println(" Yards");
            }
        }

        if (numFeet > 0) {
            System.out.print(numFeet);
            if (numFeet == 1) {
                System.out.println(" Foot");
            } else {
                System.out.println(" Feet");
            }
        }

        if (numInches > 0) {
            System.out.print(numInches);
            if (numInches == 1) {
                System.out.println(" Inch");
            } else {
                System.out.println(" Inches");
            }
        }
    }
}