package Programs;

public class BankAccount {
    private double balance;

    public double getBalance(){
        return balance;
    }
    public void deposit(double amount){
        if(amount > 0){
            this.balance += amount;
        }
    }
}
