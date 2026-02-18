public class CheckingAccount extends Account {

    public CheckingAccount(int accountNumber, String pin, double balance) {
        super(accountNumber, pin, balance);
    }

    @Override
    public void withdraw(double amount) throws Exception {
        withdraw(amount, "");
    }

    @Override
    public void withdraw(double amount, String description) throws Exception {
        double overdraftLimit = 500; // Checking account allows overdraft
        if (amount <= 0) throw new Exception("Withdrawal must be positive.");
        if (amount > getBalance() + overdraftLimit) throw new Exception("Overdraft limit exceeded!");
        setBalance(getBalance() - amount);
        System.out.println("Withdrawal successful. Balance: " + getBalance());
        if (!description.isEmpty()) System.out.println("Note: " + description);
    }
}


