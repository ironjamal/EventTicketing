package sets.payment;

public class CashPayment implements Payable {
    public boolean pay(double amount) {
        System.out.printf("Cash payment: %.2f%n", amount);
        return true;
    }
}
