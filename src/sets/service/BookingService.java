package sets.service;

import java.util.ArrayList;

import sets.booking.Booking;
import sets.booking.Customer;
import sets.discount.DiscountStrategy;
import sets.events.Event;
import sets.exceptions.PaymentFailedException;
import sets.notification.NotificationChannel;
import sets.payment.Payable;
import sets.payment.Refundable;
import sets.refund.RefundPolicy;
import sets.repository.BookingRepository;

public class BookingService {
    private final BookingRepository repository;
    private final RefundPolicy refundPolicy;
    private final NotificationChannel notification;

    private int counter = 1;

    public BookingService(BookingRepository repository,
                          RefundPolicy refundPolicy,
                          NotificationChannel notification) {
        if (repository == null || refundPolicy == null || notification == null) {
            throw new IllegalArgumentException("Invalid service dependencies");
        }

        this.repository = repository;
        this.refundPolicy = refundPolicy;
        this.notification = notification;
    }

    public Booking createBooking(Customer customer) {
        Booking b = new Booking("B" + counter++, customer);
        repository.save(b);

        System.out.println("Booking created: " + b.getBookingId());
        return b;
    }

    public void addItem(String id, Event event, int quantity) {
        Booking b = repository.findById(id);
        b.addItem(event, quantity);
        repository.save(b);
    }

    public void applyDiscount(String id, DiscountStrategy discount) {
        Booking b = repository.findById(id);
        b.setDiscount(discount);
        repository.save(b);
    }

    public double checkout(String id, Payable payment) {
        if (payment == null) {
            throw new IllegalArgumentException("Payment cannot be null");
        }

        Booking b = repository.findById(id);

        if (b.isPaid() || b.isCancelled()) {
            throw new IllegalStateException("Cannot checkout booking");
        }

        double total = b.calculateTotalAfterDiscount();
        System.out.println("Checking out " + id);

        if (!payment.pay(total)) {
            throw new PaymentFailedException("Payment failed");
        }

        b.markPaid(total);
        repository.save(b);

        notification.send(b.getCustomer().getEmail(),
                          "Booking paid: " + id);

        System.out.printf("Total paid: %.2f%n", total);
        return total;
    }

    public void cancel(String id, Refundable payment) {
        if (payment == null) {
            throw new IllegalArgumentException("Payment cannot be null");
        }

        Booking b = repository.findById(id);

        if (b.isPaid() == false || b.isCancelled()) {
            throw new IllegalStateException("Cannot cancel booking");
        }

        double refund = refundPolicy.calculateRefund(b.getAmountPaid());

        payment.refund(refund);
        b.markCancelled();
        repository.save(b);

        notification.send(b.getCustomer().getEmail(),
                          "Booking cancelled. Refund: " + refund);

        System.out.printf("Booking cancelled. Refund: %.2f%n", refund);
    }
}
