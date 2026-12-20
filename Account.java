// Parent class: common data and behaviour of every bank account
public class Account {
    private int accountNumber;
    private String holderName;
    protected double balance;   // protected so child classes can use it

    public Account(int accountNumber, String holderName, double openingBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = openingBalance;
    }

    public int getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }

    public String getType() { return "Account"; }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than 0.");
        }
        balance = balance + amount;
    }

    // Child classes override this to apply their own rules
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than 0.");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance.");
        }
        balance = balance - amount;
    }

    public void display() {
        System.out.printf("%-10d %-15s %-10s Rs. %.2f%n",
                accountNumber, holderName, getType(), balance);
    }
}
