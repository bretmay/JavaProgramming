package unitFour;

import java.util.Scanner;

public class LabProgram {

   /**
    * Converts boat speed from knots to miles per hour.
    * 1 knot = 1.15078 mph
    */
   public static int knotsToMph(double knots) {
      return (int)(knots * 1.15078);
   }

   public static void main(String[] args) {
      Scanner scnr = new Scanner(System.in);
      double inputKnots;

      // Tell the user what to do
      System.out.println("Enter the boat speed in knots:");

      inputKnots = scnr.nextDouble();
      System.out.printf("%d\n", knotsToMph(inputKnots));
   }
}