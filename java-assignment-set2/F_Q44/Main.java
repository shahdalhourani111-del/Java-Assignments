public class Main {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
        acc.accountHolder = "Sara";
        acc.balance = 100;
        acc.displayBalance();
        acc.deposit(250);
        acc.displayBalance();
    }
}
