package SimpleBankingSystem;

public class Main {
    public static void main(String[] args) {

        BankAccount account = new BankAccount(1001, "Ali Hassan", 5000);

        Customer customer = new Customer(1, "Ali", account);
        Admin admin = new Admin(99, "SystemAdmin");

        customer.viewBalance();
        customer.deposit(1500);
        customer.withdraw(2000);
        customer.withdraw(10000);

        admin.viewAccount(account);
        admin.closeAccount(account);
    }
}
