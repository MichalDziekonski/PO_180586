public class BankAccount {
    private String owner;
    private double baalnce;

    public BankAccount(String owner, double baalnce) {
        this.owner = owner;
        this.baalnce = baalnce;
    }

    public class Transaction {
        private String description;
        private double amount;

        public Transaction(double amount) {
            this.amount = amount;
        }

        public void print() {
            System.out.println(owner + ": " + this.amount);
        }
    }
}
