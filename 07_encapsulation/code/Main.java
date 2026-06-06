class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    public BankAccount(String accountNumber, String accountHolderName,double initialBalance) {

        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;

        if(initialBalance >= 0){
            this.balance = initialBalance;
        }else{
            this.balance = 0;
        }
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if(amount > 0){
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if(amount > 0 && amount <= balance){
            balance -= amount;
        }
    }
}

public class Main {
    public static void main(String[] args) {

        BankAccount SBI = new BankAccount("P4D1273", "Bhai", 5000);

        SBI.deposit(2000);
        SBI.withdraw(1000);

        System.out.println("Balance: " +SBI.getBalance()); // output will be 6000
    }
}