import java.util.*;

class BankAccount {
    String accountNumber;
    String holderName;
    double balance;

    ArrayList<String> transactions = new ArrayList<>();

    BankAccount(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Add transaction (store only last 5)
    void addTransaction(String detail) {
        if (transactions.size() == 5) {
            transactions.remove(0); // remove oldest
        }
        transactions.add(detail);
    }

    // Deposit
    void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }
        balance += amount;
        addTransaction("Deposit ₹" + amount);
        System.out.println("Deposit successful. New balance: ₹" + balance);
    }

    // Withdraw
    void withdraw(double amount) {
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
        System.out.println("Withdraw successful. Remaining balance: ₹" + balance);
    }

    // Show mini statement
    void showMiniStatement() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }
        System.out.println("\n--- Mini Statement ---");
        int count = 1;
        for (String t : transactions) {
            System.out.println(count + ". " + t);
            count++;
        }
    }
}

public class ATMSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Sample account
        BankAccount acc = new BankAccount("1001", "Karthika", 5000);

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
                    System.out.println("Current Balance: ₹" + acc.balance);
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double d = sc.nextDouble();
                    acc.deposit(d);
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double w = sc.nextDouble();
                    acc.withdraw(w);
                    break;

                case 4:
                    acc.showMiniStatement();
                    break;

                case 5:
                    System.out.println("Thank you! Visit again.");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
