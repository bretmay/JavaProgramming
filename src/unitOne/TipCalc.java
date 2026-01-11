package unitOne;
import java.util.Scanner;

public class TipCalc {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double bill = in.nextDouble();
        double percentage = in.nextDouble();
        double tip = bill * percentage / 100.0;
        System.out.printf("Tip: $%.2f%n", tip);
    }
}