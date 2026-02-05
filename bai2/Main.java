package bai2;

public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.setAccountNumber("123456789");
        account.setOwnerName("Tran Thi B");
        account.setBalance(1000000);

        account.displayInfo();

        account.deposit(500000);
        account.displayInfo();

        account.withdraw(300000);
        account.displayInfo();

        account.withdraw(2000000);
        account.displayInfo();
    }
}
