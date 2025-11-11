package projectbank;
public class Account {
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    public Account(String accountNumber, String accountHolderName) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = 0.0;
    }

    public synchronized void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Deposit amount must be positive.");
        }
        balance += amount;
        System.out.println("Deposited ₹" + amount + " into " + accountNumber);
    }

    public synchronized void withdraw(double amount)
            throws InvalidAmountException, InsufficientBalanceException {
        if (amount <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be positive.");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance!");
        }
        balance -= amount;
        System.out.println("Withdrawn ₹" + amount + " from " + accountNumber);
    }

    public synchronized void transfer(Account receiver, double amount)
            throws InvalidAmountException, InsufficientBalanceException {
        if (receiver == null) {
            throw new IllegalArgumentException("Destination account not found.");
        }
        withdraw(amount);
        receiver.deposit(amount);
        System.out.println("Transferred ₹" + amount + " from " + accountNumber +
                           " to " + receiver.getAccountNumber());
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return "Account Number: " + accountNumber +
                ", Holder: " + accountHolderName +
                ", Balance: ₹" + balance;
    }
}

