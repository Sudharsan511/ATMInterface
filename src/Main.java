import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ATM atm = new ATM();

        System.out.println("========================================");
        System.out.println("          ATM INTERFACE");
        System.out.println("========================================");

        Account currentAccount = Login.login(scanner, atm);

        if (currentAccount == null) {
            scanner.close();
            return;
        }

        int choice;

        while (true) {

            System.out.println("\n========================================");
            System.out.println("              MAIN MENU");
            System.out.println("========================================");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Fast Cash");
            System.out.println("5. Change PIN");
            System.out.println("6. Account Details");
            System.out.println("7. Exit");
            System.out.println("========================================");

            System.out.print("Enter your choice : ");

            try {

                choice = scanner.nextInt();
                scanner.nextLine();

            } catch (InputMismatchException e) {

                System.out.println("Invalid Input!");

                scanner.nextLine();

                continue;
            }

            switch (choice) {

                case 1:

                    atm.checkBalance(currentAccount);

                    break;

                case 2:

                    System.out.print("Enter Deposit Amount : ₹");

                    double deposit = scanner.nextDouble();
                    scanner.nextLine();

                    if (atm.deposit(currentAccount, deposit)) {

                        System.out.println("Amount Deposited Successfully.");

                    } else {

                        System.out.println("Invalid Amount.");

                    }

                    break;

                case 3:

                    System.out.print("Enter Withdrawal Amount : ₹");

                    double withdraw = scanner.nextDouble();
                    scanner.nextLine();

                    if (atm.withdraw(currentAccount, withdraw)) {

                        System.out.println("Withdrawal Successful.");

                    } else {

                        System.out.println("Insufficient Balance or Invalid Amount.");

                    }

                    break;

                case 4:

                    System.out.println("\n========== FAST CASH ==========");

                    System.out.println("1. ₹500");
                    System.out.println("2. ₹1000");
                    System.out.println("3. ₹2000");
                    System.out.println("4. ₹5000");

                    System.out.print("Choose Option : ");

                    int fastChoice = scanner.nextInt();
                    scanner.nextLine();

                    double amount = 0;

                    switch (fastChoice) {

                        case 1:
                            amount = 500;
                            break;

                        case 2:
                            amount = 1000;
                            break;

                        case 3:
                            amount = 2000;
                            break;

                        case 4:
                            amount = 5000;
                            break;

                        default:
                            System.out.println("Invalid Choice.");
                            continue;

                    }

                    if (atm.fastCash(currentAccount, amount)) {

                        System.out.println("Please collect your cash.");

                    } else {

                        System.out.println("Insufficient Balance.");

                    }

                    break;

                case 5:

                    System.out.print("Enter Old PIN : ");

                    int oldPin = scanner.nextInt();

                    System.out.print("Enter New PIN : ");

                    int newPin = scanner.nextInt();

                    scanner.nextLine();

                    if (atm.changePin(currentAccount, oldPin, newPin)) {

                        System.out.println("PIN Changed Successfully.");

                    } else {

                        System.out.println("Invalid PIN.");

                    }

                    break;

                case 6:

                    atm.displayAccount(currentAccount);

                    break;

                case 7:

                    System.out.print("\nAre you sure you want to exit? (Y/N): ");

                    char exit = scanner.next().toUpperCase().charAt(0);

                    if (exit == 'Y') {

                        System.out.println("\n========================================");
                        System.out.println(" Thank you for using ATM Interface");
                        System.out.println(" Have a Nice Day!");
                        System.out.println("========================================");

                        scanner.close();

                        return;

                    }

                    break;

                default:

                    System.out.println("Invalid Choice.");

            }

        }

    }

}