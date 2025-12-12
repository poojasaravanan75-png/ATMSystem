import java.util.*;

class BankAccount {
    private String accountNumber;
    private String holderName;
    private double balance;

    private ArrayList<String> transactions = new ArrayList<>();

    public BankAccount(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    // Add a transaction (only last 5)
    private void addTransaction(String entry) {
        if (transactions.size() == 5) {
            transactions.remove(0); // remove oldest
        }
        transactions.add(entry);
    }

    // Deposit operation
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount! Try again.");
            return;
        }
        balance += amount;
        addTransaction("Deposit ₹" + amount);
        System.out.println("Deposit successful. New balance: ₹" + balance);
    }

    // Withdraw operation
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance!");
            return;
        }

        balance -= amount;
        addTransaction("Withdraw ₹" + amount);
        System.out.println("Withdrawal successful. New balance: ₹" + balance);
    }

    // Mini-statement
    public void printMiniStatement() {
        if (transactions.isEmpty()) {
            System.out.println("No recent transactions.");
            return;
        }

        System.out.println("\n--- Mini Statement (Last 5 Transactions) ---");
        for (int i = 0; i < transactions.size(); i++) {
            System.out.println((i + 1) + ". " + transactions.get(i));
        }
    }
}

public class ATMSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Creating a sample bank account
        BankAccount acc = new BankAccount("123456789", "Pooja", 5000);

        while (true) {
            System.out.println("\n--- ATM Menu ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Mini Statement");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Current Balance: ₹" + acc.getBalance());
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    acc.deposit(sc.nextDouble());
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    acc.withdraw(sc.nextDouble());
                    break;

                case 4:
                    acc.printMiniStatement();
                    break;

                case 5:
                    System.out.println("Thank you for using ATM!");
                    return;

                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}
