import java.util.HashMap;
import java.util.Map;

// Stores all accounts in a HashMap (key = account number) and handles bank operations
public class Bank {
    private Map<Integer, Account> accounts = new HashMap<>();

    public void createAccount(Account account) {
        if (accounts.containsKey(account.getAccountNumber())) {
            throw new IllegalArgumentException("Account number already exists.");
        }
        accounts.put(account.getAccountNumber(), account);
    }

    public Account findAccount(int accountNumber) {
        Account acc = accounts.get(accountNumber);
        if (acc == null) {
            throw new IllegalArgumentException("Account not found.");
        }
        return acc;
    }

    public void transfer(int fromNo, int toNo, double amount) throws InsufficientBalanceException {
        if (fromNo == toNo) {
            throw new IllegalArgumentException("Cannot transfer to the same account.");
        }
        Account from = findAccount(fromNo);
        Account to = findAccount(toNo);
        from.withdraw(amount);   // if this fails, deposit below never runs
        to.deposit(amount);
    }

    public void displayAll() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }
        System.out.printf("%-10s %-15s %-10s %s%n", "Acc No", "Name", "Type", "Balance");
        for (Account acc : accounts.values()) {
            acc.display();
        }
    }
}
