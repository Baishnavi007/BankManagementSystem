import java.util.Scanner;

public class BankAccountSimulator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create account
        System.out.print("Enter account holder name: ");
        String name = sc.nextLine();
        SavingsAccount account = new SavingsAccount(name, 1000, 2000); // base 1000, daily limit 2000

        int choice;
        do {
            System.out.println("\n====== BANK MENU ======");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Reset Daily Withdrawal Limit");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double dep = sc.nextDouble();
                    account.deposit(dep);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double wd = sc.nextDouble();
                    account.withdraw(wd);
                    break;
                case 3:
                    account.displayBalance(); // updated display
                    break;
                case 4:
                    account.printTransactionHistory();
                    break;
                case 5:
                    account.resetDailyLimit();
                    break;
                case 6:
                    System.out.println("✅ Exiting... Thank you for using BankAccountSimulator!");
                    break;
                default:
                    System.out.println("❌ Invalid choice. Try again.");
            }
        } while (choice != 6);

        sc.close();
    }
}
