public class BankAcc {
    private String accNumber;
    private String accHolder;
    private double balance;

    public BankAcc(String accNumber, String accHolder, double balance) {
        this.accNumber = accNumber;
        this.accHolder = accHolder;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
public void add(double amount) {
        if (amount > 0 && amount <= balance) {
            balance += amount;
        }

    }
// nad
    public double checkBalance() {
        return balance;
    }
}