import java.util.*;

// Abstract class to enforce abstraction
abstract class BankOperations {
    public abstract void deposit(double amount);
    public abstract void withdraw(double amount);
    public abstract double checkBalance();
}

// Account class using Encapsulation, Inheritance, Polymorphism
class Account extends BankOperations {
    private static int nextAccountNumber = 1001;

    private int accountNumber;
    private String name;
    private String password;
    private double balance;

    public Account(String name, String password, double initialBalance) {
        this.accountNumber = nextAccountNumber++;
        this.name = name;
        this.password = password;
        this.balance = initialBalance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public boolean checkPassword(String inputPassword) {
        return this.password.equals(inputPassword);
    }

    // Polymorphism through method overriding
    @Override
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
        } else {
            balance += amount;
            System.out.println("Rs." + amount + " deposited successfully.");
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("Rs." + amount + " withdrawn successfully.");
        }
    }

    @Override
    public double checkBalance() {
        return balance;
    }
}

// Main class
public class BankApp {
    private static Scanner scanner = new Scanner(System.in);
    private static Map<Integer, Account> accounts = new HashMap<>();
    private static Account loggedInAccount = null;

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n=== IINO - Java Banking System ===");
            if (loggedInAccount == null) {
                System.out.println("1. Create Account");
                System.out.println("2. Login");
                System.out.println("0. Exit");
                System.out.print("Enter your choice: ");
                choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        createAccount();
                        break;
                    case 2:
                        login();
                        break;
                    case 0:
                        System.out.println("Thanks for using the IINO Bank App.");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            } else {
                System.out.println("Welcome, " + loggedInAccount.getName());
                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Check Balance");
                System.out.println("4. Logout");
                System.out.print("Enter your choice: ");
                choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        handleDeposit();
                        break;
                    case 2:
                        handleWithdraw();
                        break;
                    case 3:
                        System.out.println("Current Balance: Rs." + loggedInAccount.checkBalance());
                        break;
                    case 4:
                        loggedInAccount = null;
                        System.out.println("Logged out successfully.");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            }
        } while (choice != 0);
    }

    private static void createAccount() {
        scanner.nextLine();  // Consume newline
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Choose a password: ");
        String password = scanner.nextLine();

        System.out.print("Initial Deposit (Rs.): ");
        double initialBalance = scanner.nextDouble();

        Account newAcc = new Account(name, password, initialBalance);
        accounts.put(newAcc.getAccountNumber(), newAcc);

        System.out.println("Account created successfully! Your Account Number is: " + newAcc.getAccountNumber());
    }

    private static void login() {
        System.out.print("Enter Account Number: ");
        int accNo = scanner.nextInt();

        scanner.nextLine();  // consume newline
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        Account acc = accounts.get(accNo);

        if (acc != null && acc.checkPassword(password)) {
            loggedInAccount = acc;
            System.out.println("Login successful!");
        } else {
            System.out.println("Invalid account number or password.");
        }
    }

    private static void handleDeposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = scanner.nextDouble();
        loggedInAccount.deposit(amount);
    }

    private static void handleWithdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();
        loggedInAccount.withdraw(amount);
    }
}
