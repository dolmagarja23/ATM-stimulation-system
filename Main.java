import java.util.ArrayList;import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ATM atm = new ATM();
        ArrayList<Account> accounts = atm.loadData();

        System.out.println("----- ATM SIMULATION SYSTEM -----");

        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        Account userAccount = null;

        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accNo && acc.getPin().equals(pin)) {
                userAccount = acc;
                break;
            }
        }

        if (userAccount == null) {
            System.out.print("Create new account as (1) Savings or (2) Checking: ");
            int type = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter initial deposit: ");
            double initial = sc.nextDouble();
            sc.nextLine();
            
            if (type == 1)
         userAccount = new SavingsAccount(accNo, pin, initial);
         else
          userAccount = new CheckingAccount(accNo, pin, initial);



            accounts.add(userAccount);
            System.out.println("New account created successfully!");
        }

        int choice;
        do {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");
            choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter amount: ");
                        double amt = sc.nextDouble();
                        sc.nextLine();
                        userAccount.deposit(amt);
                        atm.logTransaction(userAccount, "Deposit", amt);
                    }
                    case 2 -> {
                        System.out.print("Enter amount: ");
                        double amt = sc.nextDouble();
                        sc.nextLine();
                        userAccount.withdraw(amt);
                        atm.logTransaction(userAccount, "Withdrawal", amt);
                    }
                    case 3 -> System.out.println("Current Balance: " + userAccount.getBalance());
                    case 4 -> {
                        atm.saveData(accounts);
                        System.out.println("Thank you for using ATM.");
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 4);
    }
}