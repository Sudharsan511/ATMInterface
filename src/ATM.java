public class ATM {

    private Account account;

    // Constructor
    public ATM() {
        account = FileManager.loadAccount();
    }

    // Login
    public Account login(int accountNumber, int pin) {

        if (account != null &&
                account.getAccountNumber() == accountNumber &&
                account.getPin() == pin) {

            return account;
        }

        return null;
    }

    // Check Balance
    public void checkBalance(Account account) {

        System.out.printf("\nCurrent Balance : ₹%.2f%n",
                account.getBalance());

    }

    // Deposit
    public boolean deposit(Account account, double amount) {

        if (!Validation.isValidDeposit(amount)) {
            return false;
        }

        account.setBalance(account.getBalance() + amount);

        FileManager.saveAccount(account);

        return true;
    }

    // Withdraw
    public boolean withdraw(Account account, double amount) {

        if (!Validation.isValidWithdrawal(amount)) {
            return false;
        }

        if (amount > account.getBalance()) {
            return false;
        }

        account.setBalance(account.getBalance() - amount);

        FileManager.saveAccount(account);

        return true;
    }

    // Fast Cash
    public boolean fastCash(Account account, double amount) {

        return withdraw(account, amount);

    }

    // Change PIN
    public boolean changePin(Account account,
                             int oldPin,
                             int newPin) {

        if (account.getPin() != oldPin) {
            return false;
        }

        if (!Validation.isValidPin(newPin)) {
            return false;
        }

        account.setPin(newPin);

        FileManager.saveAccount(account);

        return true;
    }

    // Display Account Details
    public void displayAccount(Account account) {

        System.out.println("\n========== ACCOUNT DETAILS ==========");

        System.out.printf("%-20s : %d%n",
                "Account Number",
                account.getAccountNumber());

        System.out.printf("%-20s : %s%n",
                "Account Holder",
                account.getAccountHolderName());

        System.out.printf("%-20s : ₹%.2f%n",
                "Current Balance",
                account.getBalance());

    }

}