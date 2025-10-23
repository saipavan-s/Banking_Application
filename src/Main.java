public class Main {
    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount(2001, "Sai Pavan", 10000, 4.0);
        sa.displayAccountDetails();
        sa.deposit(2000);
        sa.addInterest();
        sa.withdraw(12000); // should show limit exceeded
        sa.checkBalance();

        System.out.println("\n-----------------------\n");

        CurrentAccount ca = new CurrentAccount(3001, "Pavan Shankar", 5000, 3000);
        ca.displayAccountDetails();
        ca.withdraw(7000); // overdraft used
        ca.checkBalance();
    }
}

