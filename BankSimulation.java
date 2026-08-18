
// Class representing a bank account
class BankAccount {

    // Private fields for data security
    private String accountHolder;
    private double balance;
    private String history = "";

    // Constructor to initialize account details
    public BankAccount(String name, double initialBalance) {

        accountHolder = name;
        balance = initialBalance;

        history += "Initial Balance: Rs." + initialBalance + "\n";
    }

    // Method to deposit money
    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Error: Deposit amount must be positive!");
            return;
        }

        balance = balance + amount;

        history += "Deposited: Rs." + amount + "\n";

        System.out.println("Deposited: Rs." + amount);
    }

    // Method to withdraw money
    public void withdraw(double amount) {

        // Prevent withdrawal greater than available balance
        if (amount > balance) {

            System.out.println("Error: Insufficient Balance!");

        } else if (amount <= 0) {

            System.out.println("Error: Withdrawal amount must be positive!");

        } else {

            balance = balance - amount;

            history += "Withdrawn: Rs." + amount + "\n";

            System.out.println("Withdrawn: Rs." + amount);
        }
    }

    // Method to check current balance
    public void checkBalance() {

        System.out.println("Current Balance: Rs." + balance);
    }

    // Method to display transaction history
    public void printHistory() {

        System.out.println("\n========== TRANSACTION HISTORY ==========");
        System.out.println("Account Holder: " + accountHolder);
        System.out.println(history);
        System.out.println("Final Balance: Rs." + balance);
        System.out.println("==========================================");
    }
}

// Main class
public class BankSimulation {

    public static void main(String[] args) {

        // Create a bank account
        BankAccount account = new BankAccount("Harika", 5000);

        // Check balance
        account.checkBalance();

        // Deposit money
        account.deposit(1000);

        // Withdraw money
        account.withdraw(2000);

        // This withdrawal should fail
        account.withdraw(6000);

        // Display transaction history
        account.printHistory();
    }
}