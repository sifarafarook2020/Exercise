package Encapsulation;
import java.util.Scanner;
public class BankAccount {
    private String accountNumber;
    private double balance;
    private String accountHolderName;

    // Constructor
    public BankAccount(String ac, double bal, String name) {
        this.accountNumber = ac;
        this.balance = bal;
        this.accountHolderName = name;
    }

    // Deposit money
    public void deposit(double amountDeposit) {
        if (amountDeposit < 0.0) {
            System.out.println("❌ Invalid amount, please enter a positive number.");
        } else {
            this.balance = this.balance + amountDeposit;
            System.out.println("✅ Deposit successful!");
        }
    }

    // Withdraw money
    public void withdraw(double amountWithdrawal) {
        if (amountWithdrawal > this.balance) {
            System.out.println("⚠️ Not enough balance!");
        } else {
            this.balance = this.balance - amountWithdrawal;
            System.out.println("✅ You have successfully withdrawn " + amountWithdrawal);
        }
    }

    // Get balance
    public double getBalance() {
        return balance;
    }
}
