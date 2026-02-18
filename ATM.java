import java.io.*;import java.text.SimpleDateFormat;import java.util.ArrayList;import java.util.Date;
public class ATM implements FileManager {

    private final String FILE_NAME = "accounts.dat";
    private final String TRANSACTION_FILE = "transactions.txt";

    // Save account data
    @Override
    public void saveData(ArrayList<Account> accounts) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(accounts);
        } catch (IOException e) {
            System.out.println("Error saving account data.");
        }
    }

    // Load account data
    @Override
    public ArrayList<Account> loadData() {
        ArrayList<Account> accounts = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            accounts = (ArrayList<Account>) ois.readObject();
        } catch (Exception e) {
            // File may not exist first time
        }
        return accounts;
    }

    // Log transactions
    public void logTransaction(Account acc, String type, double amount) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TRANSACTION_FILE, true))) {
            String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
            bw.write(timestamp + " | " + acc.getAccountNumber() + " | " + type + " | " + amount + " | Balance: " + acc.getBalance());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error logging transaction.");
        }
    }
}