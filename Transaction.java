import java.util.Date;

public class Transaction {
    String type;
    double amount;
    double balance;
    Date date;

    public Transaction(String type, double amount, double balance) {
        this.type = type;
        this.amount = amount;
        this.balance = balance;
        this.date = new Date();
    }

    public void display() {
        System.out.println(date + " | " + type + " | Amount: " + amount + " | Balance: " + balance);
    }
}