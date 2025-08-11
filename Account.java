import java.util.ArrayList;
import java.util.List;

class Account {
    protected String accountNumber;
    protected String accountHolderName;
    protected double balance;
    protected List<Transaction> transactionHistory;
    
    // Constructor
    public Account(String accountNumber, String accountHolderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        
        if (initialBalance > 0) {
            transactionHistory.add(new Transaction("OPENING", initialBalance, balance));
        }
    }
    
    // Constructor overloading
    public Account(String accountNumber, String accountHolderName) {
        this(accountNumber, accountHolderName, 0.0);
    }
    
    // Deposit method
    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Deposit amount must be positive!");
            return false;
        }
        
        this.balance += amount;
        transactionHistory.add(new Transaction("DEPOSIT", amount, balance));
        System.out.println("✅ Successfully deposited ₹" + amount);
        System.out.println("💰 Current balance: ₹" + balance);
        return true;
    }
    
    // Withdraw method
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Withdrawal amount must be positive!");
            return false;
        }
        
        if (amount > balance) {
            System.out.println("❌ Insufficient balance! Available: ₹" + balance);
            return false;
        }
        
        this.balance -= amount;
        transactionHistory.add(new Transaction("WITHDRAW", amount, balance));
        System.out.println("✅ Successfully withdrawn ₹" + amount);
        System.out.println("💰 Current balance: ₹" + balance);
        return true;
    }
    
    // Check balance
    public double getBalance() {
        return balance;
    }
    
    // Display account info
    public void displayAccountInfo() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("📋 ACCOUNT INFORMATION");
        System.out.println("=".repeat(50));
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Current Balance: ₹" + String.format("%.2f", balance));
        System.out.println("Account Type: " + this.getClass().getSimpleName());
    }
    
    // Display transaction history
    public void displayTransactionHistory() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("📊 TRANSACTION HISTORY - " + accountHolderName.toUpperCase());
        System.out.println("=".repeat(80));
        
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        
        System.out.println("Type       | Amount     | Balance    | Timestamp");
        System.out.println("-".repeat(80));
        
        for (Transaction transaction : transactionHistory) {
            System.out.println(transaction);
        }
        System.out.println("-".repeat(80));
        System.out.println("Total Transactions: " + transactionHistory.size());
    }
    
    // Getters
    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolderName() { return accountHolderName; }
    public List<Transaction> getTransactionHistory() { return transactionHistory; }
}
