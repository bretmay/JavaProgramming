package unitFour;

import java.util.Scanner;

public class LabProgram2 {

   // Reads user-entered boat speeds into an array
   public static void getBoatSpeeds(double[] speeds, int count, Scanner scnr) {
      System.out.println("Please enter " + count + " boat speeds in knots:");
      for (int i = 0; i < count; ++i) {
         speeds[i] = scnr.nextDouble();
      }
   }

   // Outputs only speeds that are ABOVE or EQUAL to the minimum safe speed
   public static void outputSafeSpeeds(double[] speeds, int count, double minSafeSpeed) {
      System.out.println("Boat speeds that meet or exceed the minimum safe speed:");
      for (int i = 0; i < count; ++i) {
         if (speeds[i] >= minSafeSpeed) {
            System.out.print(speeds[i] + " ");
         }
      }
      System.out.println(); // final newline
   }

   public static void main(String[] args) {
      Scanner scnr = new Scanner(System.in);

      double[] boatSpeeds = new double[20];
      int numSpeeds;
      double minSafeSpeed;

      // Tell the user what the program does
      System.out.println("This program reads boat speeds in knots and displays only the speeds");
      System.out.println("that meet or exceed a minimum safe speed.\n");

      // Ask how many speeds the user will enter
      System.out.println("How many boat speeds will you enter?");
      numSpeeds = scnr.nextInt();

      // Read the speeds
      getBoatSpeeds(boatSpeeds, numSpeeds, scnr);

      // Ask for the minimum safe speed
      System.out.println("Enter the minimum safe speed in knots:");
      minSafeSpeed = scnr.nextDouble();

      // Output the filtered speeds
      outputSafeSpeeds(boatSpeeds, numSpeeds, minSafeSpeed);
   }
}