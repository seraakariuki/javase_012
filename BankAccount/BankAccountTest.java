// BankAccountTest.java
public class BankAccountTest {

    public static void main(String[] args) {

        BankAccount acc1 = new BankAccount("A001", "Alice", 1000);
        BankAccount acc2 = new BankAccount("A002", "Bob", 2000);
        BankAccount acc3 = new BankAccount("A003", "Carol", 1500);

        acc1.deposit(500);
        acc2.withdraw(300);

        acc1.applyInterest();
        acc2.applyInterest();
        acc3.applyInterest();

        acc1.displayAccount();
        acc2.displayAccount();
        acc3.displayAccount();

        System.out.println("Total Accounts: " + BankAccount.getTotalAccounts());

        BankAccount.setInterestRate(0.05); // change to 5%
    }
}

