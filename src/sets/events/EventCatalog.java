package sets.events;

import java.util.ArrayList;

public class EventCatalog {
    private ArrayList<Event> events = new ArrayList<>();

    public void addEvent(Event event) {
        if (event == null) {
            throw new IllegalArgumentException("Event cannot be null");
        }

        if (findEvent(event.getEventCode()) != null) {
            throw new IllegalArgumentException("Event already exists");
        }

        events.add(event);
    }

    public Event findEvent(String code) {
        for (Event event : events) {
            if (event.getEventCode().equals(code)) {
                return event;
            }
        }
        return null;
    }

    public Event findByCode(String code) {
        Event event = findEvent(code);

        if (event == null) {
            throw new IllegalArgumentException("Event not found");
        }

        return event;
    }
}
