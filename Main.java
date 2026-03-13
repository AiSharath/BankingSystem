import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        BankService bank = new BankService();

        while (true) {

            System.out.println("\n---- Banking System ----");
            System.out.println("1 Register");
            System.out.println("2 Login");
            System.out.println("3 Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.println("Name:");
                    String name = sc.nextLine();

                    System.out.println("Address:");
                    String address = sc.nextLine();

                    System.out.println("Phone:");
                    String phone = sc.nextLine();

                    System.out.println("Password:");
                    String password = sc.nextLine();

                    System.out.println("Initial Deposit:");
                    double deposit = sc.nextDouble();

                    bank.registerUser(name, address, phone, password, deposit);

                    break;

                case 2:

                    System.out.println("Account Number:");
                    int acc = sc.nextInt();

                    sc.nextLine();
                    System.out.println("Password:");
                    String pass = sc.nextLine();

                    User user = bank.login(acc, pass);

                    if (user == null) {
                        System.out.println("Login failed.");
                        break;
                    }

                    userMenu(bank, user);

                    break;
            }
        }
    }

    static void userMenu(BankService bank, User user) {

        while (true) {

            System.out.println("\n1 Deposit");
            System.out.println("2 Withdraw");
            System.out.println("3 Transfer");
            System.out.println("4 Statement");
            System.out.println("5 Logout");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.println("Amount:");
                    user.account.deposit(sc.nextDouble());
                    break;

                case 2:
                    System.out.println("Amount:");
                    user.account.withdraw(sc.nextDouble());
                    break;

                case 3:
                    System.out.println("Receiver Account:");
                    int r = sc.nextInt();

                    System.out.println("Amount:");
                    double amt = sc.nextDouble();

                    bank.transfer(user, r, amt);
                    break;

                case 4:
                    user.account.showStatement();
                    break;

                case 5:
                    return;
            }
        }
    }
}