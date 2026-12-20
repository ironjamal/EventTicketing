package sets.discount;

public class FixedAmountDiscount implements DiscountStrategy {
    private double amount;

    public FixedAmountDiscount(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Invalid discount");
        }
        this.amount = amount;
    }

    public double apply(double total) {
        return Math.max(0, total - amount);
    }
}
