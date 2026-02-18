import java.io.Serializable;
public abstract class Account implements Serializable {
    private int accountNumber;
    private double balance;
    private String pin;

    public Account(int accountNumber, String pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    // Encapsulation
    public int getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }
    public String getPin() { return pin; }

    protected void setBalance(double balance) { this.balance = balance; }

    // Deposit methods (polymorphism - overloading)
    public void deposit(double amount) {
        deposit(amount, "");
    }

    public void deposit(double amount, String description) {
        if (amount <= 0) {
            System.out.println("Deposit must be positive.");
            return;
        }
        balance += amount;
        System.out.println("Deposit successful. Balance: " + balance);
        if (!description.isEmpty()) System.out.println("Note: " + description);
    }

    // Withdraw methods (to be overridden)
    public abstract void withdraw(double amount) throws Exception;
    public abstract void withdraw(double amount, String description) throws Exception;
}