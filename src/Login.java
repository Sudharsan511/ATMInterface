import java.util.Scanner;

public class Login {

    public static Account login(Scanner scanner, ATM atm) {

        int attempts = 3;

        while (attempts > 0) {

            System.out.println("\n========================================");
            System.out.println("              ATM LOGIN");
            System.out.println("========================================");

            System.out.print("Enter Account Number : ");
            int accountNumber = scanner.nextInt();

            System.out.print("Enter PIN            : ");
            int pin = scanner.nextInt();
            scanner.nextLine();

            Account account = atm.login(accountNumber, pin);

            if (account != null) {

                System.out.println("\nLogin Successful!");
                System.out.println("Welcome, " + account.getAccountHolderName());

                return account;

            }

            attempts--;

            System.out.println("\nInvalid Account Number or PIN!");

            if (attempts > 0) {
                System.out.println("Remaining Attempts : " + attempts);
            }

        }

        System.out.println("\nToo many failed attempts.");
        System.out.println("Application Closed.");

        return null;
    }
}