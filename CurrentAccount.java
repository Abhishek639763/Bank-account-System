class CurrentAccount extends Account {
    private double overdraftLimit;
    
    public CurrentAccount(String accountNumber, String accountHolderName, 
                         double initialBalance, double overdraftLimit) {
        super(accountNumber, accountHolderName, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }
    
    // Method Overriding - withdraw with overdraft facility
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Withdrawal amount must be positive!");
            return false;
        }
        
        double availableAmount = balance + overdraftLimit;
        if (amount > availableAmount) {
            System.out.println("❌ Insufficient funds! Available (including overdraft): ₹" + availableAmount);
            return false;
        }
        
        this.balance -= amount;
        transactionHistory.add(new Transaction("WITHDRAW", amount, balance));
        System.out.println("✅ Successfully withdrawn ₹" + amount);
        System.out.println("💰 Current balance: ₹" + balance);
        
        if (balance < 0) {
            System.out.println("⚠️  Using overdraft: ₹" + Math.abs(balance));
        }
        
        return true;
    }
    
    @Override
    public void displayAccountInfo() {
        super.displayAccountInfo();
        System.out.println("Overdraft Limit: ₹" + overdraftLimit);
        if (balance < 0) {
            System.out.println("⚠️  Overdraft Used: ₹" + Math.abs(balance));
        }
    }
}