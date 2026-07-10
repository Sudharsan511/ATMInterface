public class Validation {

    public static boolean isValidAccountNumber(int accountNumber) {
        return accountNumber > 0;
    }

    public static boolean isValidPin(int pin) {
        return pin >= 1000 && pin <= 9999;
    }

    public static boolean isValidDeposit(double amount) {
        return amount > 0;
    }

    public static boolean isValidWithdrawal(double amount) {
        return amount > 0;
    }

}