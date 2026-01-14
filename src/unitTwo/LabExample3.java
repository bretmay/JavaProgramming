package unitTwo;

import java.util.Scanner;

public class LabExample3 {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);

        int month;
        int day;
        int year;
        boolean isLeapYear;
        boolean isValidDate;

        System.out.println("This program checks whether a date is valid.");
        System.out.println("Enter month, day, and year:");

        month = scnr.nextInt();
        day = scnr.nextInt();
        year = scnr.nextInt();

        isValidDate = true;
        isLeapYear = false;

        // Determine if it's a leap year
        if ((year % 4) == 0) {
            if ((year % 100) == 0) {
                if ((year % 400) == 0) {
                    isLeapYear = true;
                }
            } else {
                isLeapYear = true;
            }
        }

        // Validate month
        if (month < 1 || month > 12) {
            isValidDate = false;
        }
        // Validate day based on month
        else if (month == 1 || month == 3 || month == 5 || month == 7 ||
                 month == 8 || month == 10 || month == 12) {
            if (day < 1 || day > 31) {
                isValidDate = false;
            }
        }
        else if (month == 4 || month == 6 || month == 9 || month == 11) {
            if (day < 1 || day > 30) {
                isValidDate = false;
            }
        }
        else if (month == 2) {
            if (isLeapYear) {
                if (day < 1 || day > 29) {
                    isValidDate = false;
                }
            } else {
                if (day < 1 || day > 28) {
                    isValidDate = false;
                }
            }
        }

        if (isValidDate) {
            System.out.println("Valid date");
        } else {
            System.out.println("Invalid date");
        }
    }
}