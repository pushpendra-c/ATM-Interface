import java.util.Scanner;

class BankAccount {
    private double balance;
    
    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
    
    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }
}

class ATM {
    private BankAccount account;
    private Scanner scanner;
    
    public ATM(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }
    
    public void showMenu() {
        System.out.println("\n=== ATM Menu ===");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");
    }
    
    public void checkBalance() {
        System.out.printf("Your current balance is: $%.2f%n", account.getBalance());
    }
    
    public void deposit() {
        System.out.print("Enter amount to deposit: $");
        double amount = scanner.nextDouble();
        if (account.deposit(amount)) {
            System.out.printf("Successfully deposited $%.2f%n", amount);
            System.out.printf("New balance: $%.2f%n", account.getBalance());
        } else {
            System.out.println("Invalid amount. Please enter a positive value.");
        }
    }
    
    public void withdraw() {
        System.out.print("Enter amount to withdraw: $");
        double amount = scanner.nextDouble();
        if (amount <= 0) {
            System.out.println("Invalid amount. Please enter a positive value.");
        } else if (amount > account.getBalance()) {
            System.out.println("Insufficient balance. Transaction failed.");
        } else if (account.withdraw(amount)) {
            System.out.printf("Successfully withdrew $%.2f%n", amount);
            System.out.printf("Remaining balance: $%.2f%n", account.getBalance());
        } else {
            System.out.println("Transaction failed. Please try again.");
        }
    }
    
    public void start() {
        System.out.println("Welcome to the ATM!");
        while (true) {
            showMenu();
            int choice = scanner.nextInt();
            switch (choice) {
                case 1: checkBalance(); break;
                case 2: deposit(); break;
                case 3: withdraw(); break;
                case 4:
                    System.out.println("Thank you for using our ATM. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}

public class ATMInterface {
    public static void main(String[] args) {
        BankAccount userAccount = new BankAccount(1000.00);
        ATM atm = new ATM(userAccount);
        atm.start();
    }
}
