package Encapsulation;
import java.util.Scanner;
public class BankAccess {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get user details
        System.out.print("Enter Account Holder Name: ");
        String name = input.nextLine();

        System.out.print("Enter Account Number: ");
        String accNumber = input.nextLine();

        System.out.print("Enter Starting Balance: ");
        double startBalance = input.nextDouble();

        // Create BankAccount object
        BankAccount account = new BankAccount(accNumber, startBalance, name);

        int choice;
        do {
            System.out.println("\n--- Bank Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = input.nextDouble();
                    account.deposit(depositAmount);
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = input.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;

                case 3:
                    System.out.println("💰 Current Balance: " + account.getBalance());
                    break;

                case 4:
                    System.out.println("👋 Thank you! Exiting...");
                    break;

                default:
                    System.out.println("❌ Invalid choice. Try again!");
            }
        } while (choice != 4);

        input.close();
    }
}




