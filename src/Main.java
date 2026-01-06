


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Customer customer = new Customer(1, "janya", "1234");
        Wallet wallet = new Wallet(1000);
        WalletService service = new WalletService(wallet);

        Scanner sc = new Scanner(System.in);

        int attempts = 3;
        boolean loggedIn = false;

        while (attempts > 0) {
            System.out.println("Enter username:");
            String user = sc.next();

            System.out.println("Enter password:");
            String pass = sc.next();

            if (user.equals(customer.getUsername()) &&
                pass.equals(customer.getPassword())) {
                loggedIn = true;
                break;
            } else {
                attempts--;
                System.out.println("Invalid credentials. Attempts left: " + attempts);
            }
        }

        if (!loggedIn) {
            System.out.println("Too many failed attempts. Access denied.");
            return;
        }

        System.out.println("Login successful!");

        // Menu-driven flow
        while (true) {
            System.out.println("\n1. View Balance");
            System.out.println("2. Credit Amount");
            System.out.println("3. Debit Amount");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        service.showBalance();
                        break;

                    case 2:
                        System.out.print("Enter amount to credit: ");
                        service.creditAmount(sc.nextDouble());
                        System.out.println("Amount credited successfully.");
                        break;

                    case 3:
                        System.out.print("Enter amount to debit: ");
                        service.debitAmount(sc.nextDouble());
                        System.out.println("Amount debited successfully.");
                        break;

                    case 4:
                        service.showTransactions();
                        break;

                    case 5:
                        System.out.println("Thank you! Exiting...");
                        return;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
