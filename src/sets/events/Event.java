package sets.events;

public abstract class Event {
    private final String eventCode;
    private final String title;
    private final double basePrice;

    public Event(String code, String title, double price) {
        if (code == null || code.trim().isEmpty() ||
            title == null || title.trim().isEmpty() || price < 0) {
            throw new IllegalArgumentException("Invalid event data");
        }

        this.eventCode = code;
        this.title = title;
        this.basePrice = price;
    }

    public String getEventCode() {
        return eventCode;
    }

    public String getTitle() {
        return title;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public abstract double calculateTicketPrice();
}
