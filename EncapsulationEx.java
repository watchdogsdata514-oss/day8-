class BankAccount {
    private double balance = 0;

    public void setBalance(double amount) {
        this.balance = amount;
    }

    public double getBalance() {
        return balance;
    }
}

public class EncapsulationEx {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.setBalance(30000);
        System.out.println("Balance:" + account.getBalance());

    }
}