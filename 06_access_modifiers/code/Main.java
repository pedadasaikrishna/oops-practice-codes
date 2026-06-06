class BankAccount{
    String accountNumber;
    String accountHolderName;
    private double balance;

    public void setBalance(double balance){
        this.balance = balance;
    }
    public double getBalance(){
        return balance;
    }
}
public class Main {
    public static void main(String[] args) {
        BankAccount SBI = new BankAccount();
        SBI.accountNumber = "P4D1237";
        SBI.accountHolderName = "Rocky Bhai";
        SBI.setBalance(1000.0);
        System.out.println("Account Number: " + SBI.accountNumber);
        System.out.println("Account Holder Name: " + SBI.accountHolderName);    
        System.out.println("Balance: " + SBI.getBalance());
        // if we try to access balance directly, it will give an error because balance is private
        // System.out.println("Balance: " + SBI.balance); // This will give an error 
        // if you want to see, then uncomment the above line and try to run the code, you will see the error message in the console
    }
}
