import java.io.*;

public class FileManager {

    private static final String FILE_NAME = "data/account.txt";

    // Load Account from File
    public static Account loadAccount() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return null;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line = reader.readLine();

            if (line != null) {

                String[] data = line.split(",");

                int accountNumber = Integer.parseInt(data[0]);
                String accountHolderName = data[1];
                int pin = Integer.parseInt(data[2]);
                double balance = Double.parseDouble(data[3]);

                return new Account(
                        accountNumber,
                        accountHolderName,
                        pin,
                        balance
                );
            }

        } catch (IOException e) {

            System.out.println("Error loading account.");

        }

        return null;
    }

    // Save Account to File
    public static void saveAccount(Account account) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            writer.write(
                    account.getAccountNumber() + "," +
                    account.getAccountHolderName() + "," +
                    account.getPin() + "," +
                    account.getBalance()
            );

        } catch (IOException e) {

            System.out.println("Error saving account.");

        }

    }

}