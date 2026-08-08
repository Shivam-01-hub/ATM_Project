import java.util.Scanner;

// Class to represent a Bank Account
class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    // Constructor
    public BankAccount(String accountNumber, String accountHolderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            this.balance = 0;
            System.out.println("Initial balance cannot be negative. Set to 0.");
        }
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit method
    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount! Deposit amount must be positive.");
            return false;
        }
        balance += amount;
        System.out.println("Deposit successful! Amount: $" + amount);
        System.out.println("New Balance: $" + balance);
        return true;
    }

    // Withdrawal method with sufficient balance validation
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount! Withdrawal amount must be positive.");
            return false;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance! Available balance: $" + balance);
            return false;
        }
        balance -= amount;
        System.out.println("Withdrawal successful! Amount: $" + amount);
        System.out.println("New Balance: $" + balance);
        return true;
    }

    // Balance check method
    public void checkBalance() {
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: $" + balance);
    }
}

// Class to represent the ATM
class ATM {
    private BankAccount account;
    private Scanner scanner;

    // Constructor
    public ATM(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    // Display menu
    public void displayMenu() {
        System.out.println("\n==============================");
        System.out.println("     WELCOME TO THE ATM        ");
        System.out.println("==============================");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.println("==============================");
    }

    // Run the ATM interaction
    public void run() {
        int choice;
        do {
            displayMenu();
            System.out.print("Enter your choice: ");
            
            // Validate menu choice input
            while (!scanner.hasNextInt()) {
                System.out.print("Invalid input! Please enter a number: ");
                scanner.next();
            }
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    account.checkBalance();
                    break;
                case 2:
                    performDeposit();
                    break;
                case 3:
                    performWithdrawal();
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please select a number between 1 and 4.");
            }
        } while (choice != 4);
    }

    // Perform deposit with validation
    private void performDeposit() {
        System.out.print("Enter amount to deposit: ");
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input! Please enter a valid amount: ");
            scanner.next();
        }
        double amount = scanner.nextDouble();
        account.deposit(amount);
    }

    // Perform withdrawal with validation
    private void performWithdrawal() {
        System.out.print("Enter amount to withdraw: ");
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input! Please enter a valid amount: ");
            scanner.next();
        }
        double amount = scanner.nextDouble();
        account.withdraw(amount);
    }
}

// Main class to run the ATM program
public class ATM_Project {
    public static void main(String[] args) {
        // Create a bank account
        BankAccount account = new BankAccount("ACC123456", "Demo User", 1000.0);

        // Create ATM and run
        ATM atm = new ATM(account);
        atm.run();
    }
}
