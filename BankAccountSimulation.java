import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class BankAccountSimulation {
    private static List<Account> accounts = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("🏦 Welcome to Java Bank Account Simulation!");
        System.out.println("=".repeat(50));

        // Demo with pre-created accounts
        initializeDemoAccounts();

        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    performTransaction();
                    break;
                case 3:
                    viewAccountInfo();
                    break;
                case 4:
                    viewTransactionHistory();
                    break;
                case 5:
                    demonstrateOOPConcepts();
                    break;
                case 6:
                    listAllAccounts();
                    break;
                case 7:
                    System.out.println("🙏 Thank you for using Java Bank Simulation!");
                    running = false;
                    break;
                default:
                    System.out.println("❌ Invalid choice! Please try again.");
            }
        }
        scanner.close();
    }

    private static void initializeDemoAccounts() {
        accounts.add(new SavingsAccount("SAV001", "Alice Johnson", 5000, 3.5));
        accounts.add(new CurrentAccount("CUR001", "Bob Smith", 10000, 5000));
        accounts.add(new Account("ACC001", "Charlie Brown", 2500));
        System.out.println("✅ Demo accounts created successfully!");
    }

    private static void displayMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("🏦 BANK ACCOUNT SIMULATION MENU");
        System.out.println("=".repeat(40));
        System.out.println("1. 🆕 Create New Account");
        System.out.println("2. 💰 Perform Transaction");
        System.out.println("3. 📋 View Account Information");
        System.out.println("4. 📊 View Transaction History");
        System.out.println("5. 📚 Show Object-Oriented Programming");
        System.out.println("6. 📋 List All Accounts");
        System.out.println("7. 🚪 Exit");
        System.out.println("=".repeat(40));
    }

    private static void createAccount() {
        System.out.println("\n🆕 CREATE NEW ACCOUNT");
        System.out.println("-".repeat(30));

        System.out.println("1. Regular Account");
        System.out.println("2. Savings Account");
        System.out.println("3. Current Account");

        int type = getIntInput("Choose account type: ");
        String accNum = "ACC" + String.format("%03d", accounts.size() + 1);

        System.out.print("Enter account holder name: ");
        String name = scanner.nextLine();

        double initialBalance = getDoubleInput("Enter initial balance: ");

        switch (type) {
            case 1:
                accounts.add(new Account(accNum, name, initialBalance));
                break;
            case 2:
                double interestRate = getDoubleInput("Enter interest rate (%): ");
                accounts.add(new SavingsAccount(accNum, name, initialBalance, interestRate));
                break;
            case 3:
                double overdraft = getDoubleInput("Enter overdraft limit: ");
                accounts.add(new CurrentAccount(accNum, name, initialBalance, overdraft));
                break;
            default:
                System.out.println("❌ Invalid type! Creating regular account.");
                accounts.add(new Account(accNum, name, initialBalance));
        }

        System.out.println("✅ Account created successfully! Account Number: " + accNum);
    }

    private static void performTransaction() {
        Account account = selectAccount();
        if (account == null)
            return;

        System.out.println("\n💰 TRANSACTION MENU");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        if (account instanceof SavingsAccount) {
            System.out.println("3. Add Interest");
        }

        int choice = getIntInput("Choose transaction type: ");

        switch (choice) {
            case 1:
                double depositAmount = getDoubleInput("Enter deposit amount: ");
                account.deposit(depositAmount);
                break;
            case 2:
                double withdrawAmount = getDoubleInput("Enter withdrawal amount: ");
                account.withdraw(withdrawAmount);
                break;
            case 3:
                if (account instanceof SavingsAccount) {
                    ((SavingsAccount) account).addInterest();
                } else {
                    System.out.println("❌ Invalid option for this account type!");
                }
                break;
            default:
                System.out.println("❌ Invalid choice!");
        }
    }

    private static void viewAccountInfo() {
        Account account = selectAccount();
        if (account != null) {
            account.displayAccountInfo();
        }
    }

    private static void viewTransactionHistory() {
        Account account = selectAccount();
        if (account != null) {
            account.displayTransactionHistory();
        }
    }

    private static void demonstrateOOPConcepts() {
        System.out.println("\n🔧 DEMONSTRATING OOP CONCEPTS");
        System.out.println("=".repeat(50));

        // Inheritance demonstration
        System.out.println("\n1️⃣ INHERITANCE:");
        System.out.println("• Account is the parent class");
        System.out.println("• SavingsAccount and CurrentAccount extend Account");

        // Polymorphism demonstration (Method Overriding)
        System.out.println("\n2️⃣ POLYMORPHISM (Method Overriding):");
        Account regularAcc = new Account("DEMO1", "Demo User", 1000);
        SavingsAccount savingsAcc = new SavingsAccount("DEMO2", "Demo Saver", 1000, 5.0);

        System.out.println("\n🔸 Regular Account withdraw behavior:");
        regularAcc.withdraw(1000);

        System.out.println("\n🔸 Savings Account withdraw behavior (with minimum balance):");
        savingsAcc.withdraw(500); // Should fail due to minimum balance

        // Constructor Overloading
        System.out.println("\n3️⃣ CONSTRUCTOR OVERLOADING:");
        Account acc1 = new Account("DEMO3", "User1", 500);
        Account acc2 = new Account("DEMO4", "User2"); // Uses overloaded constructor
        System.out.println("• Account with initial balance: ₹" + acc1.getBalance());
        System.out.println("• Account without initial balance: ₹" + acc2.getBalance());

        // Encapsulation
        System.out.println("\n4️⃣ ENCAPSULATION:");
        System.out.println("• Private fields: balance, transactionHistory");
        System.out.println("• Public methods: deposit(), withdraw(), getBalance()");
        System.out.println("• Data is accessed through controlled methods only");
    }

    private static void listAllAccounts() {
        System.out.println("\n📋 ALL ACCOUNTS");
        System.out.println("=".repeat(60));

        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }

        System.out.printf("%-10s %-20s %-15s %-15s%n", "Acc No.", "Holder Name", "Balance", "Type");
        System.out.println("-".repeat(60));

        for (Account acc : accounts) {
            System.out.printf("%-10s %-20s ₹%-14.2f %-15s%n",
                    acc.getAccountNumber(),
                    acc.getAccountHolderName(),
                    acc.getBalance(),
                    acc.getClass().getSimpleName());
        }
    }

    private static Account selectAccount() {
        if (accounts.isEmpty()) {
            System.out.println("❌ No accounts available! Create an account first.");
            return null;
        }

        listAllAccounts();
        System.out.print("\nEnter account number: ");
        String accNum = scanner.nextLine();

        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accNum)) {
                return acc;
            }
        }

        System.out.println("❌ Account not found!");
        return null;
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        return value;
    }

    private static double getDoubleInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("Please enter a valid amount: ");
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        return value;
    }
}
