class SavingsAccount extends Account {
    private double interestRate;
    private double minimumBalance;
    
    public SavingsAccount(String accountNumber, String accountHolderName, 
                         double initialBalance, double interestRate) {
        super(accountNumber, accountHolderName, initialBalance);
        this.interestRate = interestRate;
        this.minimumBalance = 1000.0;
    }
    
    // Method Overriding - withdraw with minimum balance check
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Withdrawal amount must be positive!");
            return false;
        }
        
        if ((balance - amount) < minimumBalance) {
            System.out.println("❌ Cannot withdraw! Minimum balance of ₹" + minimumBalance + " required.");
            System.out.println("💡 Available for withdrawal: ₹" + (balance - minimumBalance));
            return false;
        }
        
        return super.withdraw(amount);
    }
    
    // Method specific to SavingsAccount
    public void addInterest() {
        double interest = balance * (interestRate / 100);
        balance += interest;
        transactionHistory.add(new Transaction("INTEREST", interest, balance));
        System.out.println("💰 Interest added: ₹" + String.format("%.2f", interest));
        System.out.println("💰 Current balance: ₹" + balance);
    }
    
    @Override
    public void displayAccountInfo() {
        super.displayAccountInfo();
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Minimum Balance: ₹" + minimumBalance);
    }
}
