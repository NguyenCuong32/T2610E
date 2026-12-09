package oop_encapsulation;

public class MainOE {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.deposit(500_000);
        account.withdraw(150_000);

        try {
            account.withdraw(400_000);
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }

        System.out.println("Số dư: " + account.getBalance() + " đồng");
    }
}
