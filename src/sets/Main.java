package sets;

import sets.booking.Customer;
import sets.discount.PercentageDiscount;
import sets.events.Concert;
import sets.events.Event;
import sets.events.EventCatalog;
import sets.exceptions.PaymentFailedException;
import sets.notification.EmailNotification;
import sets.notification.SmsNotification;
import sets.payment.CreditCardPayment;
import sets.payment.WalletPayment;
import sets.refund.FullRefundPolicy;
import sets.refund.HalfRefundPolicy;
import sets.repository.BookingRepository;
import sets.repository.InMemoryBookingRepository;
import sets.service.BookingService;

public class Main {
    public static void main(String[] args) {

        System.out.println("SMART EVENT TICKETING SYSTEM");

        EventCatalog cat = new EventCatalog();

        Event concert = new Concert(
                "CNC-01", "Live Concert", 400,
                "Artist Name", 100
        );

        cat.addEvent(concert);

        Customer cust = new Customer(
                "Ahmed Ali", "ahmed@example.com", "01000000000"
        );

        System.out.println("\nTEST 1");

        BookingService s1 = new BookingService(
                new InMemoryBookingRepository(),
                new FullRefundPolicy(),
                new EmailNotification()
        );

        String id1 = s1.createBooking(cust).getBookingId();

        s1.addItem(id1, cat.findByCode("CNC-01"), 2);
        s1.applyDiscount(id1, new PercentageDiscount(10));

        CreditCardPayment card = new CreditCardPayment("1234567812345678");

        s1.checkout(id1, card);
        s1.cancel(id1, card);

        try {
            s1.cancel(id1, card);
        } catch (IllegalStateException e) {
            System.out.println("Second cancellation is not allowed.");
        }

        System.out.println("\nTEST 2");

        BookingService s2 = new BookingService(
                new InMemoryBookingRepository(),
                new HalfRefundPolicy(),
                new SmsNotification()
        );

        String id2 = s2.createBooking(cust).getBookingId();

        s2.addItem(id2, cat.findByCode("CNC-01"), 2);
        s2.applyDiscount(id2, new PercentageDiscount(10));

        WalletPayment wallet = new WalletPayment(2000);

        s2.checkout(id2, wallet);
        s2.cancel(id2, wallet);

        System.out.println("\nTEST 3");

        BookingRepository repository3 = new InMemoryBookingRepository();

        BookingService s3 = new BookingService(
                repository3,
                new FullRefundPolicy(),
                new EmailNotification()
        );

        String id3 = s3.createBooking(cust).getBookingId();

        s3.addItem(id3, cat.findByCode("CNC-01"), 2);
        s3.applyDiscount(id3, new PercentageDiscount(10));

        WalletPayment poorWallet = new WalletPayment(100);

        try {
            s3.checkout(id3, poorWallet);
        } catch (PaymentFailedException e) {
            System.out.println("Payment failed as expected.");
        }

        System.out.println("Booking paid? " +
                repository3.findById(id3).isPaid());

        System.out.println("\nDEMO FINISHED");
    }
}
