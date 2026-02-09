package SimpleBankingSystem;

public class Admin extends User {

    public Admin(int userId, String username) {
        super(userId, username);
    }

    public void viewAccount(BankAccount account) {
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Account Holder: " + account.getAccountHolderName());
        System.out.println("Balance: " + account.getBalance());
    }

    public void closeAccount(BankAccount account) {
        System.out.println("Account " + account.getAccountNumber() + " closed by admin " + username);
    }
}
