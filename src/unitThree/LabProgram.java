package unitThree;

// 3.7 LAB Example
// Reads two integers and prints every number between them that is divisible by 3.

import java.util.Scanner;

public class LabProgram {
    public static void main(String[] args) {

      Scanner scnr = new Scanner(System.in);
      int startNum;
      int endNum;
      int i;

      startNum = scnr.nextInt();
      endNum = scnr.nextInt();

      if (endNum < startNum) {
         System.out.println("Second integer can't be less than the first.");
      }
      else {
         for (i = startNum; i <= endNum; i++) {
            if (i % 3 == 0) {
               System.out.print(i + " ");
            }
         }
         System.out.println();
      }
        
    }
}