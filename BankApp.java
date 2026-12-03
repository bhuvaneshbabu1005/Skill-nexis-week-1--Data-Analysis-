import java.util.Scanner;

/**
 * Bank Management Console App (Basic Version) - Week 1 Mini Project
 * Menu-driven: Deposit, Withdraw, Check Balance, Exit.
 * Uses: Scanner, loops, conditional statements.
 */
public class BankApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 0.0;
        boolean running = true;

        System.out.println("=================================");
        System.out.println("   Welcome to Simple Bank App");
        System.out.println("=================================");

        while (running) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number between 1 and 4.");
                sc.next(); // discard the bad token
                continue;
            }
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    if (!sc.hasNextDouble()) {
                        System.out.println("Invalid amount!");
                        sc.next();
                        break;
                    }
                    double deposit = sc.nextDouble();
                    if (deposit <= 0) {
                        System.out.println("Deposit must be greater than 0.");
                    } else {
                        balance += deposit;
                        System.out.printf("Deposited %.2f successfully. New balance: %.2f%n", deposit, balance);
                    }
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    if (!sc.hasNextDouble()) {
                        System.out.println("Invalid amount!");
                        sc.next();
                        break;
                    }
                    double withdraw = sc.nextDouble();
                    if (withdraw <= 0) {
                        System.out.println("Withdrawal must be greater than 0.");
                    } else if (withdraw > balance) {
                        System.out.println("Insufficient balance! Available: " + String.format("%.2f", balance));
                    } else {
                        balance -= withdraw;
                        System.out.printf("Withdrew %.2f successfully. New balance: %.2f%n", withdraw, balance);
                    }
                    break;

                case 3:
                    System.out.printf("Current balance: %.2f%n", balance);
                    break;

                case 4:
                    System.out.println("Thank you for banking with us. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice! Please select 1-4.");
            }
        }
        sc.close();
    }
}
