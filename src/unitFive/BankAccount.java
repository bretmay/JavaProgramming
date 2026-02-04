package unitFive;

public class BankAccount {
    // Private fields
    private double balance;
    private String owner;

    // Constructor
    public BankAccount(String owner, double initialDeposit) {
        this.owner = owner;
        deposit(initialDeposit);   // uses mutator for validation
    }

    // Accessor (getter)
    public double getBalance() {
        return balance;
    }

    // Accessor (getter)
    public String getOwner() {
        return owner;
    }

    // Mutator (setter-like behavior)
    public void deposit(double amount) {
        if (isValidAmount(amount)) {
            balance += amount;
        }
    }

    // Mutator (setter-like behavior)
    public void withdraw(double amount) {
        if (isValidAmount(amount) && amount <= balance) {
            balance -= amount;
        }
    }

    // Private helper method
    private boolean isValidAmount(double amount) {
        return amount > 0;
    }
}
