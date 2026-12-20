package Programs;

public class BalanceStatement {
    public static void main(String[] args) {
        BankAccount ba = new BankAccount();
        ba.deposit(5000);
        System.out.println(ba.getBalance());

    }
}
