public class BaseAccount {
    protected int accountNumber;
    protected String accountHolder;
    protected double balance;

    public BaseAccount(int accountNumber, String accountHolder, double balance){
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public void deposit(double amount){
        if(amount > 0){
            balance += amount;
            System.out.println("the amount is succeffuly credited into your bank account");
        }
        else System.out.println("Enter valid amount");
    }

    public void withdraw(double amount){
        if(amount>0 && amount<=balance){
            balance -= amount;
            System.out.println("The amount succeccessfull debited in your bank account");
        }else{
            System.out.println("Insufficent balance");
        }
    }

    public void checkBalance(){
        System.out.println("The Account balance is: "+ balance);
    }

    public void displayAccountDetails() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: ₹" + balance);
    }

}

