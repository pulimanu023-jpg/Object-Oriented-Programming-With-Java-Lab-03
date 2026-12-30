
class BankAccount {

    // Private fields
    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;

        if (Double.isFinite(balance) && balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }
    }

    // Accessor (Getter)
    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    // Mutator (Setter)
    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public void setBalance(double balance) {
        if (Double.isFinite(balance) && balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Error: Balance must be finite and non-negative!");
        }
    }

    // Deposit method
    public void deposit(double amount) {
        double newBalance = balance + amount;
        if (Double.isFinite(amount) && amount > 0 && Double.isFinite(newBalance)) {
            balance = newBalance;
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (Double.isFinite(amount) && amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }
}

// Test class
public class BankAccountTest {

    public static void main(String[] args) {

        BankAccount account = new BankAccount("Manoj", 5000);

        System.out.println("Account Holder: " + account.getAccountHolder());
        System.out.println("Initial Balance: " + account.getBalance());

        // Test 1: Valid deposit
        account.deposit(1000);
        System.out.println("After Deposit: " + account.getBalance());

        // Test 2: Valid withdrawal
        account.withdraw(2000);
        System.out.println("After Withdrawal: " + account.getBalance());

        // Test 3: Attempt negative balance using setter
        account.setBalance(-500);
        System.out.println("After Negative Setter: " + account.getBalance());

        // Test 4: Attempt excessive withdrawal
        account.withdraw(10000);
        System.out.println("After Excess Withdrawal: " + account.getBalance());

        // Test 5: Attempt negative deposit
        account.deposit(-1000);
        System.out.println("After Negative Deposit: " + account.getBalance());

        // Test 6: Attempt negative initial balance
        BankAccount account2 = new BankAccount("Rahul", -2000);
        System.out.println("Second Account Balance: " + account2.getBalance());

        // Test 7: Reject non-finite values
        account.setBalance(Double.NaN);
        account.deposit(Double.POSITIVE_INFINITY);
        System.out.println("After Non-finite Values: " + account.getBalance());

        // Test 8: Reject deposits that would overflow the balance
        account.setBalance(Double.MAX_VALUE);
        account.deposit(Double.MAX_VALUE);
        System.out.println("After Overflowing Deposit: " + account.getBalance());
    }
}
