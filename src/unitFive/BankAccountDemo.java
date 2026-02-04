package unitFive;

// 5.4 Mutators, Accessors, and Private Helpers

// This is the heart of encapsulation, one of the most important principles in object‑oriented programming. You need to understand why we hide // data and how we safely expose it.
// When you define a class, you typically:
// - Keep fields private
// - Provide public methods to read or change those fields
// - Use private helper methods to validate or support internal logic
// This protects the object from invalid data and keeps the class easy to maintain.
// a mutator for setting the value, and an accessor for getting the value, known as a setter and getter method

// Accessors (Getters)
// An accessor is a public method that returns the value of a private field.
// Why accessors matter:
// - They allow controlled read‑only access
// - You can add logic later without changing the public interface
// - They prevent direct manipulation of internal data

// A mutator is a public method that changes the value of a private field.
// Why mutators matter:
// - They allow validation before changing data
// - They prevent invalid or harmful values
// - They keep the object in a safe, consistent state

// This code is in another file: BankAccount.java

// public class BankAccount {
//     // Private fields
//     private double balance;
//     private String owner;

//     // Constructor
//     public BankAccount(String owner, double initialDeposit) {
//         this.owner = owner;
//         deposit(initialDeposit);   // uses mutator for validation
//     }

//     // Accessor (getter)
//     public double getBalance() {
//         return balance;
//     }

//     // Accessor (getter)
//     public String getOwner() {
//         return owner;
//     }

//     // Mutator (setter-like behavior)
//     public void deposit(double amount) {
//         if (isValidAmount(amount)) {
//             balance += amount;
//         }
//     }

//     // Mutator (setter-like behavior)
//     public void withdraw(double amount) {
//         if (isValidAmount(amount) && amount <= balance) {
//             balance -= amount;
//         }
//     }

//     // Private helper method
//     private boolean isValidAmount(double amount) {
//         return amount > 0;
//     }
// }

public class BankAccountDemo {
    public static void main(String[] args) {
        BankAccount acct = new BankAccount("Bret", 100);

        acct.deposit(50);
        acct.withdraw(25);

        System.out.println(acct.getOwner() + "'s balance: " + acct.getBalance());
    }
}

// Encapsulation, private fields, getters/setters, and helper methods.
// 1. Private fields protect the object
// Understand that fields are private on purpose.
// 2. Getters and setters are the “gatekeepers”
// They control how data enters and leaves the object.
// 3. Validation belongs inside the class
// The class protects itself from invalid data.
// 4. Private helpers keep code clean
// They prevent duplication and make the class easier to maintain.
// 5. Encapsulation is about safety and clarity
// This is the foundation for good object‑oriented design.

// --------------------------------------------------------------------------------------------------------------------------------------------
