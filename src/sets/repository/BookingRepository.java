package sets.repository;

import java.util.ArrayList;

import sets.booking.Booking;

public interface BookingRepository {
    void save(Booking booking);
    Booking findById(String id);
    ArrayList<Booking> findAll();
}
