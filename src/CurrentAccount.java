public class CurrentAccount extends BaseAccount {
    private double overdraftLimit; // e.g., ₹5000

    public CurrentAccount(int accountNumber, String accountHolderName, double balance, double overdraftLimit) {
        super(accountNumber, accountHolderName, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println("Withdrawn ₹" + amount + " (Overdraft applied if needed).");
        } else {
            System.out.println("Withdrawal exceeds overdraft limit!");
        }
    }
}
