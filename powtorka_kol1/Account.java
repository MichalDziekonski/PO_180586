public class Account {

    private static double balance;
    private static String owner;

    public Account(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public static double getBalance() {
        return balance;
    }

    public static String getOwner() {
        return owner;
    }

    public static void setOwner(String owner) {
        Account.owner = owner;
    }

    public void deposit(double amount) {
        balance += amount;
    }
}
