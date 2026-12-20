package sets.events;

public class Conference extends Event {
    private int days;
    private double mealFee;

    public Conference(String code, String title, double price,
                      int days, double mealFee) {
        super(code, title, price);
        setDays(days);
        setMealFee(mealFee);
    }

    public void setDays(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Invalid days");
        }
        this.days = days;
    }

    public void setMealFee(double fee) {
        if (fee < 0) {
            throw new IllegalArgumentException("Invalid meal fee");
        }
        mealFee = fee;
    }

    public int getDays() {
        return days;
    }

    public double getMealFee() {
        return mealFee;
    }

    public double calculateTicketPrice() {
        return getBasePrice() + days * mealFee;
    }
}
