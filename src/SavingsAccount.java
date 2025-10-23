public class SavingsAccount extends BaseAccount {
    private double interestRate;  // e.g. 4% annual

    public SavingsAccount(int accountNumber, String accountHolderName, double balance, double interestRate) {
        super(accountNumber, accountHolderName, balance);
        this.interestRate = interestRate;
    }

    // Add interest to balance
    public void addInterest() {
        double interest = balance * (interestRate / 100);
        balance += interest;
        System.out.println("Interest added: ₹" + interest);
    }

    // Override withdraw to add limit
    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            if (amount > 10000) {  // example limit
                System.out.println("Savings account withdrawal limit exceeded!");
            } else {
                balance -= amount;
                System.out.println("Withdrawn ₹" + amount + " successfully.");
            }
        } else {
            System.out.println("Invalid withdrawal amount or insufficient funds!");
        }
    }
}
