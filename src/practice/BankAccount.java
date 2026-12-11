package practice;

public class BankAccount {
    // Instance variables (fields)
    private String owner;
    private double balance;

    // Constructor: parameter names match instance variable names
    public BankAccount(String owner, double balance) {
        // 'this.owner' refers to the instance variable; 'owner' refers to the parameter
        this.owner = owner;
        this.balance = balance;
    }

    // Method: parameter 'balance' shadows the instance variable 'balance'
    public void resetBalance(double balance) {
        // Without 'this.', 'balance = balance;' would just reassign the parameter to itself
        this.balance = balance;
    }

    //Shadowing concept
    public void deposit(double amount) {
        if (amount > 0) {
            // 'this.balance' is optional here since there is no parameter named 'balance',
            // but it is valid and unambiguous
            this.balance += amount;
        }
    }

    public void printSummary() {
        System.out.println("Owner: " + this.owner + " | Balance: $" + this.balance);
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount("Maya", 500.0);
        account.printSummary(); // Owner: Maya | Balance: $500.0

        account.deposit(150.0);
        account.printSummary(); // Owner: Maya | Balance: $650.0

        account.resetBalance(200.0);
        account.printSummary(); // Owner: Maya | Balance: $200.0
    }
}
