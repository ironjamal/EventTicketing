package sets.repository;

import java.util.ArrayList;

import sets.booking.Booking;
import sets.exceptions.BookingNotFoundException;

public class InMemoryBookingRepository implements BookingRepository {
    private ArrayList<Booking> bookings = new ArrayList<>();

    public void save(Booking booking) {
        if (booking == null) {
            throw new IllegalArgumentException("Booking cannot be null");
        }

        for (int i = 0; i < bookings.size(); i++) {
            if (bookings.get(i).getBookingId().equals(booking.getBookingId())) {
                bookings.set(i, booking);
                return;
            }
        }

        bookings.add(booking);
    }

    public Booking findById(String id) {
        for (int i = 0; i < bookings.size(); i++) {
            Booking x = bookings.get(i);
            if (x.getBookingId().equals(id)) return x;
        }

        throw new BookingNotFoundException("Booking not found: " + id);
    }

    public ArrayList<Booking> findAll() {
        return new ArrayList<>(bookings);
    }
}
