package sets.payment;

public class CreditCardPayment implements Payable, Refundable {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public boolean pay(double amount) {
        if (cardNumber == null ||
            !cardNumber.matches("\\d{16}") || amount < 0) {
            return false;
        }

        System.out.printf("Card payment: %.2f%n", amount);
        return true;
    }

    public void refund(double amount) {
        System.out.printf("Card refund: %.2f%n", amount);
    }
}
