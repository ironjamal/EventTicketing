package sets.booking;

import sets.events.Event;

public class BookingItem {
    private final Event event;
    private final int quantity;

    public BookingItem(Event event, int quantity) {
        if (event == null || quantity <= 0) {
            throw new IllegalArgumentException("Invalid booking item");
        }

        this.event = event;
        this.quantity = quantity;
    }

    public Event getEvent() {
        return event;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getSubtotal() {
        return event.calculateTicketPrice() * quantity;
    }
}
