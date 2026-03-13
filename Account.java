import java.util.*;

public class Account {

    int accountNumber;
    double balance;
    List<Transaction> transactions = new ArrayList<>();

    public Account(int accountNumber, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.balance = initialDeposit;
    }

    public void deposit(double amount) {
        balance += amount;
        transactions.add(new Transaction("Deposit", amount, balance));
        System.out.println("Deposit successful. Balance: " + balance);
    }

    public void withdraw(double amount) {

        if (amount > balance) {
            System.out.println("Insufficient Funds");
            return;
        }

        balance -= amount;
        transactions.add(new Transaction("Withdrawal", amount, balance));
        System.out.println("Withdrawal successful. Balance: " + balance);
    }

    public void showStatement() {

        for (Transaction t : transactions) {
            t.display();
        }
    }
}