import java.util.Scanner;

// Menu-driven console program
public class Main {
    static Scanner sc = new Scanner(System.in);

    // Reads a whole number safely (keeps asking until the input is valid)
    static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    // Reads a decimal number safely
    static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid amount.");
            }
        }
    }

    public static void main(String[] args) {
        Bank bank = new Bank();
        boolean running = true;

        while (running) {
            System.out.println("\n===== BANK ACCOUNT MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Check Balance");
            System.out.println("6. Add Interest (Savings)");
            System.out.println("7. View All Accounts");
            System.out.println("8. Exit");
            int choice = readInt("Enter your choice: ");

            try {
                switch (choice) {
                    case 1:
                        int no = readInt("Account number: ");
                        System.out.print("Holder name: ");
                        String name = sc.nextLine().trim();
                        if (name.isEmpty()) {
                            throw new IllegalArgumentException("Name cannot be empty.");
                        }
                        int type = readInt("Type (1 = Savings, 2 = Current): ");
                        double open = readDouble("Opening balance: ");
                        if (open < 0) {
                            throw new IllegalArgumentException("Opening balance cannot be negative.");
                        }
                        if (type == 1) {
                            if (open < 500) {
                                throw new IllegalArgumentException("Savings needs at least Rs. 500 to open.");
                            }
                            bank.createAccount(new SavingsAccount(no, name, open));
                        } else if (type == 2) {
                            bank.createAccount(new CurrentAccount(no, name, open));
                        } else {
                            throw new IllegalArgumentException("Invalid account type.");
                        }
                        System.out.println("Account created successfully.");
                        break;
                    case 2:
                        Account a = bank.findAccount(readInt("Account number: "));
                        a.deposit(readDouble("Amount to deposit: "));
                        System.out.printf("Deposited. New balance: Rs. %.2f%n", a.getBalance());
                        break;
                    case 3:
                        Account b = bank.findAccount(readInt("Account number: "));
                        b.withdraw(readDouble("Amount to withdraw: "));
                        System.out.printf("Withdrawn. New balance: Rs. %.2f%n", b.getBalance());
                        break;
                    case 4:
                        int from = readInt("From account number: ");
                        int to = readInt("To account number: ");
                        bank.transfer(from, to, readDouble("Amount to transfer: "));
                        System.out.println("Transfer successful.");
                        break;
                    case 5:
                        Account c = bank.findAccount(readInt("Account number: "));
                        System.out.printf("Balance of %s: Rs. %.2f%n", c.getHolderName(), c.getBalance());
                        break;
                    case 6:
                        Account d = bank.findAccount(readInt("Account number: "));
                        if (d instanceof SavingsAccount) {
                            ((SavingsAccount) d).addInterest(readDouble("Interest rate (%): "));
                            System.out.printf("Interest added. New balance: Rs. %.2f%n", d.getBalance());
                        } else {
                            System.out.println("Interest is only for Savings accounts.");
                        }
                        break;
                    case 7:
                        bank.displayAll();
                        break;
                    case 8:
                        running = false;
                        System.out.println("Thank you for using the Bank System.");
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (InsufficientBalanceException e) {
                System.out.println("Transaction failed: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
