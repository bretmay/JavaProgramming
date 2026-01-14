package unitTwo;

public class IAExampleCode {
    public static void main(String[] args) {
        
        // -------------------------------
        // 2.1 If-else
        // -------------------------------
        int num = 10;
        if (num > 5) {
            System.out.println("2.1: Number is greater than 5");
        } else {
            System.out.println("2.1: Number is 5 or less");
        }

        
        // -------------------------------
        // 2.2 More if-else (nested)
        // -------------------------------
        int age = 19;
        if (age < 13) {
            System.out.println("2.2: Child");
        } else if (age < 18) {
            System.out.println("2.2: Teenager");
        } else {
            System.out.println("2.2: Adult");
        }

        // -------------------------------
        // 2.3 Equality and relational operators
        // -------------------------------
        int a = 5;
        int b = 7;
        System.out.println("2.3: a == b? " + (a == b));
        System.out.println("2.3: a != b? " + (a != b));
        System.out.println("2.3: a < b? " + (a < b));
        System.out.println("2.3: a >= b? " + (a >= b));

        // -------------------------------
        // 2.4 Logical operators
        // -------------------------------
        boolean isSunny = false;
        boolean isWarm = false;
        if (isSunny && isWarm) {
            System.out.println("2.4: Great day outside");
        }
        if (isSunny || isWarm) {
            System.out.println("2.4: At least one condition is true");
        }
        if (!isWarm) {
            System.out.println("2.4: It is not warm");
        }

        // -------------------------------
        // 2.5 Switch statements
        // -------------------------------
        int dayOfWeek = 3;
        switch (dayOfWeek) {
            case 1:
                System.out.println("2.5: Monday");
                break;
            case 2:
                System.out.println("2.5: Tuesday");
                break;
            case 3:
                System.out.println("2.5: Wednesday");
                break;
            default:
                System.out.println("2.5: Another day");
                break;
        }

        // -------------------------------
        // 2.6 Boolean data type
        // -------------------------------
        boolean isRaining = true;
        if (isRaining) {
            System.out.println("2.6: Bring an umbrella");
        } else {
            System.out.println("2.6: No umbrella needed");
        }

        // -------------------------------
        // 2.7 Character operations
        // -------------------------------
        char letter = 'A';
        char nextLetter = (char)(letter + 1);  // moves to 'B'
        System.out.println("2.7: Letter = " + letter);
        System.out.println("2.7: Next letter = " + nextLetter);

        // -------------------------------
        // 2.8 Finding and replacing text in a string
        // -------------------------------
        String text = "I love programming";
        String replaced = text.replace("love", "enjoy");
        System.out.println("2.8: Original: " + text);
        System.out.println("2.8: Modified: " + replaced);

    }
}