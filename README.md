# 🏦 Bank Account Simulation

A comprehensive Java-based banking system simulation that demonstrates core Object-Oriented Programming (OOP) concepts through practical implementation. This project showcases inheritance, polymorphism, encapsulation, and method overriding in a real-world banking scenario.

## 📋 Table of Contents
- [Features](#features)
- [OOP Concepts Demonstrated](#oop-concepts-demonstrated)
- [Project Structure](#project-structure)
- [Installation & Setup](#installation--setup)
- [How to Run](#how-to-run)
- [Usage Examples](#usage-examples)
- [Technical Details](#technical-details)
- [Screenshots](#screenshots)
- [Learning Objectives](#learning-objectives)
- [Contributing](#contributing)
- [License](#license)

## ✨ Features

### Core Banking Operations
- 🆕 **Account Creation** - Create different types of bank accounts
- 💰 **Deposit Funds** - Add money to accounts with validation
- 💸 **Withdraw Funds** - Remove money with balance and rule checking
- 📊 **Transaction History** - Complete audit trail of all operations
- 💳 **Account Information** - View detailed account status

### Account Types
- 🏛️ **Regular Account** - Basic banking operations
- 💎 **Savings Account** - Interest calculation and minimum balance requirements
- 🏢 **Current Account** - Overdraft facility for business needs

### Advanced Features
- 📈 **Interest Calculation** - Automatic interest addition for savings accounts
- 🔒 **Minimum Balance Protection** - Prevents withdrawal below minimum threshold
- 🆘 **Overdraft Support** - Allow negative balance up to specified limit
- 🕐 **Timestamp Tracking** - All transactions recorded with date/time
- 🎯 **Interactive Menu System** - User-friendly console interface

## 🎓 OOP Concepts Demonstrated

| Concept | Implementation | Example |
|---------|---------------|---------|
| **Inheritance** | `SavingsAccount` and `CurrentAccount` extend `Account` | Child classes inherit deposit/withdraw methods |
| **Polymorphism** | Method overriding in child classes | Different withdraw behavior for each account type |
| **Encapsulation** | Private fields with public methods | `balance` field accessed only through controlled methods |
| **Constructor Overloading** | Multiple constructors in `Account` class | Create account with/without initial balance |
| **Method Overriding** | `withdraw()` method customized per account type | Savings accounts check minimum balance |
| **Abstraction** | Clean interfaces hide complex implementation | Simple `deposit(amount)` hides transaction logging |

## 📁 Project Structure

```
BankAccountSimulation/
├── src/
│   └── BankAccountSimulation.java    # Complete application code
├── README.md                         # This file
├── .gitignore                       # Git ignore rules
└── screenshots/                     # Program output examples (optional)
    ├── menu_interface.png
    ├── account_creation.png
    └── transaction_history.png
```

## 🛠 Installation & Setup

### Prerequisites
- ☕ **Java JDK 8+** - [Download here](https://www.oracle.com/java/technologies/downloads/)
- 💻 **Any IDE or Text Editor** (VS Code, IntelliJ IDEA, Eclipse, Notepad++)
- 🖥️ **Command Line Interface** (Terminal, Command Prompt, PowerShell)

### Verification
Check if Java is properly installed:
```bash
java -version
javac -version
```

### Quick Start
1. **Clone the repository:**
   ```bash
   git clone https://github.com/yourusername/bank-account-simulation.git
   cd bank-account-simulation
   ```

2. **Compile the code:**
   ```bash
   javac BankAccountSimulation.java
   ```

3. **Run the application:**
   ```bash
   java BankAccountSimulation
   ```

## 🚀 How to Run

### Method 1: Command Line
```bash
# Navigate to project directory
cd bank-account-simulation

# Compile the Java file
javac BankAccountSimulation.java

# Run the program
java BankAccountSimulation
```

### Method 2: VS Code
1. Open the project folder in VS Code
2. Install Java Extension Pack
3. Open `BankAccountSimulation.java`
4. Click the **▶️ Run** button above the `main` method
5. Or press **F5** for debug mode

### Method 3: IDE (IntelliJ/Eclipse)
1. Import project into your IDE
2. Set up Java SDK if not configured
3. Right-click on `BankAccountSimulation.java`
4. Select "Run 'BankAccountSimulation.main()'"

## 📖 Usage Examples

### Creating Different Account Types
```java
// Regular Account
Account regular = new Account("ACC001", "John Doe", 1000.0);

// Savings Account with 3.5% interest rate
SavingsAccount savings = new SavingsAccount("SAV001", "Jane Smith", 5000.0, 3.5);

// Current Account with ₹5000 overdraft
CurrentAccount current = new CurrentAccount("CUR001", "ABC Corp", 10000.0, 5000.0);
```

### Sample Program Flow
```
🏦 Welcome to Java Bank Account Simulation!
==========================================

📋 ALL ACCOUNTS
============================================================
Acc No.    Holder Name          Balance         Type           
------------------------------------------------------------
SAV001     Alice Johnson        ₹5000.00        SavingsAccount 
CUR001     Bob Smith            ₹10000.00       CurrentAccount 
ACC001     Charlie Brown        ₹2500.00        Account        

Enter your choice: 2

💰 TRANSACTION MENU
1. Deposit
2. Withdraw
3. Add Interest

Choose transaction type: 1
Enter deposit amount: 500
✅ Successfully deposited ₹500.0
💰 Current balance: ₹5500.0
```

## 🔧 Technical Details

### Class Hierarchy
```
Transaction
    ├── String type
    ├── double amount
    ├── double balanceAfter
    └── LocalDateTime timestamp

Account (Parent Class)
    ├── String accountNumber
    ├── String accountHolderName
    ├── double balance
    ├── List<Transaction> transactionHistory
    └── Methods: deposit(), withdraw(), displayAccountInfo()

SavingsAccount extends Account
    ├── double interestRate
    ├── double minimumBalance
    └── Overridden: withdraw() [minimum balance check]

CurrentAccount extends Account
    ├── double overdraftLimit
    └── Overridden: withdraw() [overdraft facility]
```

### Key Methods

| Method | Purpose | Return Type |
|--------|---------|-------------|
| `deposit(amount)` | Add funds to account | `boolean` |
| `withdraw(amount)` | Remove funds from account | `boolean` |
| `getBalance()` | Get current balance | `double` |
| `displayAccountInfo()` | Show account details | `void` |
| `displayTransactionHistory()` | Show all transactions | `void` |
| `addInterest()` | Add interest (Savings only) | `void` |

### Error Handling
- ✅ **Input validation** for negative amounts
- ✅ **Insufficient balance** protection
- ✅ **Minimum balance** enforcement (Savings)
- ✅ **Overdraft limit** checking (Current)
- ✅ **Account not found** handling
- ✅ **Invalid menu choice** management

## 📸 Screenshots

### Main Menu Interface
```
========================================
🏦 BANK ACCOUNT SIMULATION MENU
========================================
1. 🆕 Create New Account
2. 💰 Perform Transaction
3. 📋 View Account Information
4. 📊 View Transaction History
5. 📚 Show Object-Oriented Programming Examples
6. 📋 List All Accounts
7. 🚪 Exit
========================================
```

### Transaction History Example
```
================================================================================
📊 TRANSACTION HISTORY - ALICE JOHNSON
================================================================================
Type       | Amount       | Balance      | Timestamp
--------------------------------------------------------------------------------
OPENING    | Amount: ₹5000.00   | Balance: ₹5000.00   | Time: 2024-01-15 10:30:45
DEPOSIT    | Amount: ₹1000.00   | Balance: ₹6000.00   | Time: 2024-01-15 10:35:22
WITHDRAW   | Amount: ₹500.00    | Balance: ₹5500.00   | Time: 2024-01-15 10:40:18
INTEREST   | Amount: ₹192.50    | Balance: ₹5692.50   | Time: 2024-01-15 10:45:33
--------------------------------------------------------------------------------
Total Transactions: 4
```

## 🎯 Learning Objectives

After exploring this project, you will understand:

### Core Java Concepts
- ✅ Class and object creation
- ✅ Constructor usage and overloading
- ✅ Method definition and invocation
- ✅ Access modifiers (private, public, protected)
- ✅ Static vs instance members

### OOP Principles
- ✅ **Inheritance** - Code reuse through class extension
- ✅ **Polymorphism** - Method overriding and runtime binding
- ✅ **Encapsulation** - Data hiding and controlled access
- ✅ **Abstraction** - Simplified interfaces for complex operations

### Software Design
- ✅ Clean code practices
- ✅ Modular programming
- ✅ Error handling strategies
- ✅ User interface design
- ✅ Data structure usage (ArrayList, LocalDateTime)

### Banking Domain Knowledge
- ✅ Account management systems
- ✅ Transaction processing
- ✅ Interest calculations
- ✅ Overdraft facilities
- ✅ Audit trail maintenance

## 🧪 Testing the Application

### Test Scenarios
1. **Account Creation**
   - Create regular, savings, and current accounts
   - Test with/without initial balance
   - Verify account number generation

2. **Deposit Operations**
   - Valid positive amounts
   - Invalid negative amounts
   - Zero amount handling

3. **Withdrawal Operations**
   - Sufficient balance scenarios
   - Insufficient balance scenarios
   - Minimum balance restrictions (Savings)
   - Overdraft usage (Current)

4. **Interest Calculation**
   - Add interest to savings accounts
   - Verify correct percentage calculation
   - Check transaction recording

5. **Transaction History**
   - Verify all operations are recorded
   - Check timestamp accuracy
   - Validate transaction details

## 🤝 Contributing

Contributions are welcome! Here's how you can help:

1. **Fork** the repository
2. **Create** a feature branch (`git checkout -b feature/AmazingFeature`)
3. **Commit** your changes (`git commit -m 'Add some AmazingFeature'`)
4. **Push** to the branch (`git push origin feature/AmazingFeature`)
5. **Open** a Pull Request

### Contribution Ideas
- 🏦 Add more account types (Fixed Deposit, Recurring Deposit)
- 💳 Implement debit/credit card functionality
- 🔐 Add user authentication system
- 💱 Multi-currency support
- 📱 Create a GUI version using JavaFX
- 📊 Add data export functionality (CSV, PDF)
- 🌐 Database integration
- 📧 Email notifications for transactions


## 🙏 Acknowledgments

- Inspired by real-world banking systems
- Created for educational purposes and internship demonstration
- Thanks to the Java community 
- Special thanks to all contributors and users

---

## 📞 Contact

**Author:** [Abhishek Sharma]
**Email:** [abhishekupadhyay639763@gmail.com]
**LinkedIn:** [.in/abhishek639/]

---

## 🌟 Show Your Support

If this project helped you learn Java OOP concepts, please ⭐ **star this repository** and share it with others!

**Happy Coding! 🚀**
