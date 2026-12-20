package sets.payment;

public class WalletPayment implements Payable, Refundable {
    private double balance;

    public WalletPayment(double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Invalid balance");
        }
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public boolean pay(double amount) {
        if (amount < 0 || balance < amount) {
            return false;
        }

        balance -= amount;
        System.out.printf("Wallet payment: %.2f%n", amount);
        return true;
    }

    public void refund(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Invalid refund");
        }

        balance += amount;
        System.out.printf("Wallet refund: %.2f%n", amount);
        System.out.printf("Wallet balance: %.2f%n", balance);
    }
}
