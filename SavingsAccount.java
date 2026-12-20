// Inheritance: SavingsAccount IS-A Account, with a minimum balance rule and interest
public class SavingsAccount extends Account {
    private static final double MIN_BALANCE = 500;

    public SavingsAccount(int accountNumber, String holderName, double openingBalance) {
        super(accountNumber, holderName, openingBalance);
    }

    @Override
    public String getType() { return "Savings"; }

    // Method overriding: balance must not fall below the minimum balance
    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than 0.");
        }
        if (balance - amount < MIN_BALANCE) {
            throw new InsufficientBalanceException(
                    "Savings account must keep a minimum balance of Rs. " + MIN_BALANCE);
        }
        balance = balance - amount;
    }

    public void addInterest(double ratePercent) {
        balance = balance + (balance * ratePercent / 100);
    }
}
