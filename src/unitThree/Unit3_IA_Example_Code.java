package unitThree;

public class Unit3_IA_Example_Code {
    public static void main(String[] args) {

        
        // -----------------------------------
        // 3.1 While loops (counting down)
        // -----------------------------------
        int countdown = 5;
        while (countdown > 0) {
            System.out.println("Countdown = " + countdown);
            countdown--;  // moves toward stopping condition
        }
        System.out.println("Blast off!");

        // -----------------------------------
        // 3.2 For loops (sum of first 5 numbers)
        // -----------------------------------
        int sum = 0;
        for (int i = 1; i <= 5; i++) {
            sum = sum + i;
            System.out.println("Adding " + i + ", sum is now " + sum);
        }
        System.out.println("Final sum = " + sum);

        // -----------------------------------
        // 3.3 Nested loops (simple rectangle)
        // -----------------------------------
        for (int row = 1; row <= 3; row++) {
            String line = "";
            for (int col = 1; col <= 4; col++) {
                line = line + "* ";
            }
            System.out.println("Row " + row + " -> " + line);
        }

        // -----------------------------------
        // 3.4 Variable name scope (inner modifies outer)
        // -----------------------------------
        int total = 10;
        System.out.println("3.4: total before block = " + total);

        if (total == 10) {
            int bonus = 5;  // only exists inside this block
            total = total + bonus;
            System.out.println("total inside block = " + total);
            System.out.println("bonus inside block = " + bonus);
        }

        // // -----------------------------------
        // // 3.5 Arrays (store 4 temperatures)
        // // -----------------------------------
        int[] temps = { 72, 68, 75, 70 };
        System.out.println("Morning temp = " + temps[0]);
        System.out.println("Noon temp = " + temps[1]);
        System.out.println("Afternoon temp = " + temps[2]);
        System.out.println("Evening temp = " + temps[3]);

        // -----------------------------------
        // 3.6 Iterating through arrays (find highest temp)
        // -----------------------------------
        int highest = temps[0];

        for (int index = 1; index < temps.length; index++) {
            if (temps[index] > highest) {
                highest = temps[index];
            }
            System.out.println("3.6: Checking temps[" + index + "] = " + temps[index]);
        }

        System.out.println("3.6: Highest temperature = " + highest);
        
    }
}
