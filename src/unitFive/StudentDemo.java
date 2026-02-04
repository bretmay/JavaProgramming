package unitFive;

// 5.5 Initialization and Constructors

// When an object is created, two important things must happen:

// 1. Fields must be initialized
// (given starting values so the object is in a valid state)
// 2. A constructor must run
// (a special method that sets up the object)

// Understand these two ideas, they’ll be able to build safe, predictable classes.

// If you don’t assign a value, Java assigns a default:
// private int count;     // becomes 0
// private String name;   // becomes null

// Inline Initialization (you assign a starting value)
// private int count = 10;
// private String status = "New";

// Initialization Inside a Constructor
// public Person(String name) {
//     this.name = name;
// }

// A constructor is a special method that:
// - Has the same name as the class
// - Has no return type (not even void)
// - Runs automatically when new is used
// - Initializes the object’s fields
// - They guarantee the object starts in a valid state
// - They prevent uninitialized or unsafe data
// - They allow you to enforce rules (e.g., age cannot be negative)

public class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new Student("Bret", 101);
        Student s2 = new Student("Alice", 102, 3.8);

        s1.printInfo();
        s2.printInfo();
    }
}

// Constructors initialize objects safely and consistently.
// 1. Constructors guarantee valid objects
// Understand that constructors prevent “half‑built” objects.
// 2. Inline initialization provides safe defaults
// This avoids nulls and unexpected values.
// 3. Overloaded constructors give flexibility
// Multiple constructors let students create objects in different ways.
// 4. Constructors can call mutators
// This ensures validation happens consistently.
// 5. Private helpers keep validation clean
// They prevent duplicated logic and keep the class readable.

// --------------------------------------------------------------------------------------------------------------------------------------------
