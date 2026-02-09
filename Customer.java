package SimpleBankingSystem;

public class Customer extends User {

    private BankAccount account;

    public Customer(int userId, String username, BankAccount account) {
        super(userId, username);
        this.account = account;
    }

    public void deposit(double amount) {
        account.deposit(amount);
    }

    public void withdraw(double amount) {
        account.withdraw(amount);
    }

    public void viewBalance() {
        System.out.println("Current balance: " + account.getBalance());
    }
}
