public class SavingsAccount extends Account {

    public SavingsAccount(int accountNumber, String pin, double balance) {
        super(accountNumber, pin, balance);
    }

    @Override
    public void withdraw(double amount) throws Exception {
        withdraw(amount, "");
    }

    @Override
    public void withdraw(double amount, String description) throws Exception {
        if (amount <= 0) throw new Exception("Withdrawal must be positive.");
        if (amount > getBalance()) throw new Exception("Insufficient balance!");
        setBalance(getBalance() - amount);
        System.out.println("Withdrawal successful. Balance: " + getBalance());
        if (!description.isEmpty()) System.out.println("Note: " + description);
    }
}