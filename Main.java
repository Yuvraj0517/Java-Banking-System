import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = null;
        ArrayList<Transaction> history = new ArrayList<>();

        while (true) {
            System.out.println("\n===== BANKING MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. View Account Details");
            System.out.println("6. Calculate Interest");
            System.out.println("7. Transaction History");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                case 2:
                    if (account != null) {
                        System.out.println("This demo supports one account at a time.");
                        break;
                    }

                    System.out.print("Enter account number: ");
                    int number = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter account holder name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter opening balance: ");
                    double opening = sc.nextDouble();

                    if (opening < 0) {
                        System.out.println("Opening balance cannot be negative.");
                        break;
                    }

                    if (choice == 1) {
                        System.out.print("Enter annual interest rate (%): ");
                        double rate = sc.nextDouble();
                        account = new SavingsAccount(number, name, opening, rate);
                    } else {
                        System.out.print("Enter overdraft limit: ");
                        double limit = sc.nextDouble();
                        account = new CurrentAccount(number, name, opening, limit);
                    }

                    System.out.println("Account created successfully!");
                    break;

                case 3:
                    if (account == null) {
                        System.out.println("Create an account first.");
                        break;
                    }
                    System.out.print("Enter deposit amount: ");
                    double deposit = sc.nextDouble();
                    double oldDepositBalance = account.getBalance();
                    account.deposit(deposit);
                    if (deposit > 0 && account.getBalance() > oldDepositBalance) {
                        history.add(new Transaction("Deposit", deposit));
                    }
                    break;

                case 4:
                    if (account == null) {
                        System.out.println("Create an account first.");
                        break;
                    }
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawal = sc.nextDouble();
                    double oldBalance = account.getBalance();
                    account.withdraw(withdrawal);
                    if (withdrawal > 0 && account.getBalance() < oldBalance) {
                        history.add(new Transaction("Withdrawal", withdrawal));
                    }
                    break;

                case 5:
                    if (account == null) {
                        System.out.println("Create an account first.");
                    } else {
                        account.displayDetails();
                    }
                    break;

                case 6:
                    if (account == null) {
                        System.out.println("Create an account first.");
                    } else {
                        account.calculateInterest();
                    }
                    break;

                case 7:
                    if (history.isEmpty()) {
                        System.out.println("No transactions yet.");
                    } else {
                        System.out.println("\n--- Transaction History ---");
                        for (Transaction t : history) {
                            t.displayTransaction();
                        }
                    }
                    break;

                case 8:
                    System.out.println("Thank you for using our banking system!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
