// BankAccount.java
public class BankAccount {

    // Static members (belong to class)
    private static int totalAccounts = 0;
    public static final String bankName = "My National Bank";
    private static double interestRate = 0.03; // 3%

    // Instance members (belong to object)
    private String accountNumber;
    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
        totalAccounts++; // count every new account
    }

    // -------- Static Methods --------
    public static int getTotalAccounts() {
        return totalAccounts;
    }

    public static void setInterestRate(double rate) {
        if (rate > 0) {
            interestRate = rate;
        }
    }

    // -------- Instance Methods --------
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(accountHolder + " deposited " + amount);
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println(accountHolder + " withdrew " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void applyInterest() {
        balance += balance * interestRate;
    }

    public void displayAccount() {
        System.out.println("Bank: " + bankName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
        System.out.println("------------------------");
    }
}

