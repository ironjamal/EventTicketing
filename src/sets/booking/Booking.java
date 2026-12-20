package sets.booking;

import java.util.ArrayList;

import sets.discount.DiscountStrategy;
import sets.discount.NoDiscount;
import sets.events.Event;

public class Booking {
    private final String bookingId;
    private final Customer customer;
    private ArrayList<BookingItem> items = new ArrayList<>();

    private DiscountStrategy discount = new NoDiscount();
    private boolean paid = false;
    private boolean cancelled = false;
    private double amountPaid = 0;

    public Booking(String id, Customer customer) {
        if (id == null || id.trim().isEmpty() || customer == null) {
            throw new IllegalArgumentException("Invalid booking");
        }

        bookingId = id;
        this.customer = customer;
    }

    public String getBookingId() {
        return bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public ArrayList<BookingItem> getItems() {
        return new ArrayList<>(items);
    }

    public boolean isPaid() {
        return paid;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public void addItem(Event event, int quantity) {
        if (paid == true || cancelled == true) {
            throw new IllegalStateException("Booking cannot be changed");
        }

        items.add(new BookingItem(event, quantity));
    }

    public void setDiscount(DiscountStrategy discount) {
        if (paid == true || cancelled == true) {
            throw new IllegalStateException("Booking cannot be changed");
        }

        if (discount == null) {
            throw new IllegalArgumentException("Discount cannot be null");
        }

        this.discount = discount;
    }

    public double calculateOriginalTotal() {
        double total = 0;

        for (int i = 0; i < items.size(); i++) {
            BookingItem item = items.get(i);
            double sub = item.getSubtotal();
            total = total + sub;
        }

        return total;
    }

    public double calculateTotalAfterDiscount() {
        double original = calculateOriginalTotal();
        double result = discount.apply(original);
        return result;
    }

    public void markPaid(double amount) {
        if (paid == true || cancelled == true || amount < 0) {
            throw new IllegalStateException("Cannot pay booking");
        }

        amountPaid = amount;
        paid = true;
    }

    public void markCancelled() {
        if (paid == false || cancelled == true) {
            throw new IllegalStateException("Cannot cancel booking");
        }

        cancelled = true;
    }
}
