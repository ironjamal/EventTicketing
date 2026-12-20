package sets.discount;

public class PercentageDiscount implements DiscountStrategy {
    private double percentage;

    public PercentageDiscount(double percentage) {
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("Invalid percentage");
        }
        this.percentage = percentage;
    }

    @Override
    public double apply(double total) {
        return total - (total * percentage / 100);
    }
}
