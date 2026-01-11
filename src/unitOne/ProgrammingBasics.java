package unitOne;
//enable the app to accept input
import java.util.Scanner;

//setup a public class
public class ProgrammingBasics {
    //setup main. main is where the program will start
    public static void main(String[] args) {
        //setup your variables
        int mainDish;
        int side;
        int drink;
        int tax = 2;

        //assign prices to your variables
//        mainDish = 8;
//        side = 3;
//        drink = 2;
        tax = tax + 1;

        Scanner scnr = new Scanner(System.in);
        mainDish = scnr.nextInt();
        side = scnr.nextInt();
        drink = scnr.nextInt();

        //whitespace example
        System.out.print("Your lunch total is $");
        System.out.print(mainDish + side + drink + tax + "\n");
        System.out.print("I hope you enjoyed the lunch. Please click on the following link and fill out the survey and let us know how we did\n");
        System.out.print("https://restaurantsurvey.com" + "\n");

        //floating-point numbers and division
        double num1 = -13.0;
        double num2 = 0.0;
        double num3 = 12.0;

        System.out.print(num1 / num2 + "\n");
        System.out.print(num3 / num2 + "\n");
        System.out.print(num2 / num2 + "\n");
        System.out.print(num2 / num3 + "\n");

        //controlling the amount of decimals
        double num4 = 5.241346452345623451234;
        System.out.printf("%.5f", num4, "\n");

        //constant variables, normally try and stay away from constant variables
        final double MY_NUMBER = 2456.78;
        System.out.printf(MY_NUMBER + "\n");

        //type conversions
        int num5 = 23;
        double num6 = 100.25;
        System.out.printf(num5 * num6 + "\n");

        //type casting

        int num7 = 5;
        int num8 = 6;
        System.out.printf((double)(num7) * num8 + "\n");

    }
}