package unitThree;

// 3.8 LAB
// Reads N integers, stores them, then prints only the even ones in the order they were entered.

import java.util.Scanner;

public class LabProgram2 {
   public static void main(String[] args) {
      Scanner scnr = new Scanner(System.in);
      int[] userList = new int[20];   // Stores up to 20 integers
      int numElements;                // Number of integers the user will enter
      int userInput;                  // Temporary input holder
      int i;

      numElements = scnr.nextInt();   // First input: how many numbers follow

      // Read the user's integers
      for (i = 0; i < numElements; ++i) {
         userInput = scnr.nextInt();
         userList[i] = userInput;
      }

      // Output only the even integers
      for (i = 0; i < numElements; ++i) {
         if (userList[i] % 2 == 0) {
            System.out.print(userList[i] + " ");
         }
      }
      System.out.println();
   }
}