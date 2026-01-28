package unitFour;

import java.util.Scanner;

public class IAExamples4 {

    static int classLevelValue = 100;

    public static void main(String[] args) {

        // ---------------------------------------------------------
        // 4.1 USER-DEFINED METHOD BASICS
        // ---------------------------------------------------------
        // This section shows how to define a simple method,
        // how parameters work, and how return values work.
        System.out.println("=== 4.1 USER-DEFINED METHOD BASICS ===");
        int x = 12;
        int y = 8;
        System.out.println("Calling addNumbers(x, y)...");
        int sum = addNumbers(x, y);
        System.out.println("x = " + x);  // original values unchanged
        System.out.println("y = " + y);
        System.out.println("Returned sum = " + sum + "\n");

        // ---------------------------------------------------------
        // 4.2 HOW METHODS WORK (STEP-BY-STEP)
        // ---------------------------------------------------------
        // This section demonstrates the exact flow of a method call:
        // 1. Arguments copied into parameters
        // 2. Method body executes
        // 3. A value is returned to the caller
        System.out.println("=== 4.2 HOW METHODS WORK ===");
        int original = 7;
        System.out.println("Before call: original = " + original);
        int doubled = doubleValue(original);
        System.out.println("After call: original = " + original); // unchanged
        System.out.println("Returned doubled value = " + doubled + "\n");

        // ---------------------------------------------------------
        // 4.3 ARRAY PARAMETERS
        // ---------------------------------------------------------
        // This section demonstrates that arrays behave differently
        // from primitive values. Arrays are objects, so the reference
        // is copied, not the entire array. Modifying the array inside
        // the method changes the original array.
        System.out.println("=== 4.3 ARRAY PARAMETERS ===");
        int[] data = { 10, 20, 30, 40 };
        System.out.println("Before call:");
        printArray(data);
        int total = sumAndModify(data);
        System.out.println("After call:");
        printArray(data);  // students should see values increased by 1
        System.out.println("Returned sum = " + total + "\n");

        // ---------------------------------------------------------
        // 4.4 SCOPE OF VARIABLES AND METHODS
        // ---------------------------------------------------------
        // This section demonstrates:
        // - Local variables (inside methods)
        // - Parameter variables (copies of arguments)
        // - Class-level variables (shared across methods)
        System.out.println("=== 4.4 SCOPE ===");
        int mainValue = 50;
        System.out.println("mainValue before = " + mainValue);
        System.out.println("classLevelValue before = " + classLevelValue);
        changeValues(mainValue);
        System.out.println("mainValue after = " + mainValue); // unchanged
        System.out.println("classLevelValue after = " + classLevelValue + "\n"); // changed

        // ---------------------------------------------------------
        // 4.5 METHOD NAME OVERLOADING
        // ---------------------------------------------------------
        // This section shows how Java chooses between multiple methods
        // with the same name but different parameter lists.
        System.out.println("=== 4.5 METHOD OVERLOADING ===");
        System.out.println("multiply(3, 4) = " + multiply(3, 4));
        System.out.println("multiply(2.5, 4.0) = " + multiply(2.5, 4.0));
        System.out.println("multiply(\"Hi\", 3) = " + multiply("Hi", 3) + "\n");

        // ---------------------------------------------------------
        // 4.6 USING SCANNER IN METHODS
        // ---------------------------------------------------------
        // This section demonstrates:
        // - Passing Scanner into methods
        // - Avoiding multiple Scanners on System.in
        // - Input validation
        System.out.println("=== 4.6 SCANNER IN METHODS ===");
        Scanner sc = new Scanner(System.in);
        String name = askForName(sc);
        int height = askForHeight(sc);
        System.out.println("Hello " + name + ", height " + height + ".\n");
        sc.close();

        // ---------------------------------------------------------
        // 4.7 JAVADOC FOR METHODS
        // ---------------------------------------------------------
        // The Javadoc examples are located below in the method definitions.
        System.out.println("=== 4.7 JAVADOC DEMONSTRATION COMPLETE ===");

    }



    // ============================================================
    // 4.1 USER-DEFINED METHOD BASICS
    // ============================================================

    /**
     * Adds two integers and returns the result.
     * Demonstrates parameters, return values, and method structure.
     */
    public static int addNumbers(int a, int b) {
        System.out.println("Inside addNumbers:");
        System.out.println("  a = " + a);
        System.out.println("  b = " + b);
        int result = a + b;
        System.out.println("  result = " + result);
        System.out.println("Returning result to caller...");
        return result;
    }

    // ============================================================
    // 4.2 HOW METHODS WORK (STEP-BY-STEP)
    // ============================================================

    /**
     * Doubles the given number.
     * Shows step-by-step execution.
     */
    public static int doubleValue(int number) {
        System.out.println("Inside doubleValue:");
        System.out.println("  number received = " + number);
        int temp = number * 2;
        System.out.println("  temp = number * 2 = " + temp);
        System.out.println("Returning temp...");
        return temp;
    }

    // ============================================================
    // 4.3 ARRAY PARAMETERS
    // ============================================================

    /**
     * Sums the array AND modifies it to show reference behavior.
     * Students should notice that modifying arr[i] affects the original array.
     */
    public static int sumAndModify(int[] arr) {
        System.out.println("Inside sumAndModify:");
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            System.out.println("  arr[" + i + "] = " + arr[i]);
            sum += arr[i];
            arr[i] = arr[i] + 1; // modify array to show shared reference
        }
        System.out.println("Returning sum...");
        return sum;
    }

    public static void printArray(int[] arr) {
        System.out.print("  [ ");
        for (int n : arr) {
            System.out.print(n + " ");
        }
        System.out.println("]");
    }

    // ============================================================
    // 4.4 SCOPE OF VARIABLES AND METHODS
    // ============================================================

    /**
     * Demonstrates parameter scope vs. class-level scope.
     * - paramValue is a copy (local only)
     * - classLevelValue is shared across methods
     */
    public static void changeValues(int paramValue) {
        System.out.println("Inside changeValues:");
        System.out.println("  paramValue received = " + paramValue);
        System.out.println("  classLevelValue = " + classLevelValue);

        paramValue = 999;      // only local
        classLevelValue = 200; // modifies shared class variable

        System.out.println("  paramValue changed to = " + paramValue);
        System.out.println("  classLevelValue changed to = " + classLevelValue);
    }

    // ============================================================
    // 4.5 METHOD NAME OVERLOADING
    // ============================================================

    public static int multiply(int a, int b) {
        System.out.println("Called multiply(int, int)");
        return a * b;
    }

    public static double multiply(double a, double b) {
        System.out.println("Called multiply(double, double)");
        return a * b;
    }

    public static String multiply(String text, int times) {
        System.out.println("Called multiply(String, int)");
        String result = "";
        for (int i = 0; i < times; i++) {
            result += text;
        }
        return result;
    }

    // ============================================================
    // 4.6 USING SCANNER IN METHODS
    // ============================================================

    /**
     * Asks the user for their name.
     * Demonstrates passing Scanner into a method.
     */
    public static String askForName(Scanner sc) {
        System.out.print("Enter your name: ");
        return sc.nextLine();
    }

    /**
     * Asks the user for their age and validates input.
     * Demonstrates input validation inside a method.
     */
    public static int askForHeight(Scanner sc) {
        System.out.print("Enter your height in inches: ");
        while (!sc.hasNextInt()) {
            System.out.print("Invalid. Enter a whole number: ");
            sc.next();
        }
        return sc.nextInt();
    }

    // ============================================================
    // 4.7 JAVADOC FOR METHODS
    // ============================================================

    /**
     * Returns the larger of two integers.
     *
     * @param a the first integer
     * @param b the second integer
     * @return the larger integer
     */
    public static int max(int a, int b) {
        return (a > b) ? a : b;
    }

    /**
     * Computes the average of an array of doubles.
     *
     * @param values the array of numbers
     * @return the average value, or 0 if the array is empty
     */
    public static double average(double[] values) {
        if (values.length == 0) {
            return 0;
        }
        double total = 0;
        for (double v : values) {
            total += v;
        }
        return total / values.length;
    }

}