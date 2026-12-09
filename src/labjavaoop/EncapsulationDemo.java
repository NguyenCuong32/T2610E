package labjavaoop;

public class EncapsulationDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        System.out.println(account.deposit(100_000));
        System.out.println(account.withdraw(30_000));
        System.out.println(account.withdraw(90_000));
        System.out.println(account.deposit(-5_000));
        System.out.println(account.getBalance());
    }
}

class BankAccount {
    private static final int MAX_BALANCE = 1_000_000;
    private int balance;

    public int getBalance() {
        return balance;
    }

    public boolean deposit(int amount) {
        if (amount <= 0 || amount > MAX_BALANCE - balance) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(int amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }
}
