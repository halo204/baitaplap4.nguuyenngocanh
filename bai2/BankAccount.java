package bai2;

public class BankAccount {
    private String accountNumber;
    private String ownerName;
    private double balance;

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Nạp tiền
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Nap tien thanh cong: " + amount);
        } else {
            System.out.println("So tien nap phai lon hon 0!");
        }
    }

    // Rút tiền
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("So du khong du de rut!");
        } else if (amount <= 0) {
            System.out.println("So tien rut phai lon hon 0!");
        } else {
            balance -= amount;
            System.out.println("Rut tien thanh cong: " + amount);
        }
    }

    // Hiển thị thông tin
    public void displayInfo() {
        System.out.println("=== THONG TIN TAI KHOAN ===");
        System.out.println("So tai khoan: " + accountNumber);
        System.out.println("Chu tai khoan: " + ownerName);
        System.out.println("So du: " + balance);
        System.out.println("===========================");
    }
}
