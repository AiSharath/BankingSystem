import java.util.*;

public class BankService {

    Map<Integer, User> users = new HashMap<>();
    int accountCounter = 1001;

    public int registerUser(String name, String address, String phone, String password, double deposit) {

        int accNo = accountCounter++;

        Account acc = new Account(accNo, deposit);
        User user = new User(name, address, phone, password, acc);

        users.put(accNo, user);

        System.out.println("Registration successful.");
        System.out.println("Your Account Number: " + accNo);

        return accNo;
    }

    public User login(int accNo, String password) {

        User user = users.get(accNo);

        if (user != null && user.password.equals(password)) {
            return user;
        }

        return null;
    }

    public void transfer(User sender, int receiverAcc, double amount) {

        User receiver = users.get(receiverAcc);

        if (receiver == null) {
            System.out.println("Invalid receiver account.");
            return;
        }

        if (sender.account.balance < amount) {
            System.out.println("Insufficient funds.");
            return;
        }

        sender.account.balance -= amount;
        receiver.account.balance += amount;

        sender.account.transactions.add(
                new Transaction("Transfer Sent", amount, sender.account.balance));

        receiver.account.transactions.add(
                new Transaction("Transfer Received", amount, receiver.account.balance));

        System.out.println("Transfer successful.");
    }
}