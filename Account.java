import java.util.ArrayList;
import java.util.List;

public class Account {
    private String accountHolder;
    private double baseBalance; // initial balance
    private double balance;     // current balance
    private List<String> transactions;

    public Account(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.baseBalance = initialBalance;
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();
        transactions.add("Account created with base balance: " + initialBalance);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactions.add("Deposited: " + amount + ", Balance: " + balance);
            System.out.println("✅ Deposited " + amount + " successfully.");
        } else {
            System.out.println("❌ Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            transactions.add("Withdrew: " + amount + ", Balance: " + balance);
            System.out.println("✅ Withdrawn " + amount + " successfully.");
        } else {
            System.out.println("❌ Insufficient balance or invalid withdrawal.");
        }
    }

    public double getBalance() {
        return balance;
    }

    // New method to display balance as base + net change
    public void displayBalance() {
        double netChange = balance - baseBalance;
        System.out.println("💰 Current Balance: Base " + baseBalance + " + Net Change " + netChange + " = " + balance);
    }

    public void printTransactionHistory() {
        System.out.println("\nTransaction History for " + accountHolder + ":");
        for (String t : transactions) {
            System.out.println(t);
        }
    }
}
