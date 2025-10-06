package managers;

import models.Event;
import models.EventCategory;
import utils.FileHandler;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EventManager {
    private List<Event> events;
    private int nextId;

    public EventManager() {
        this.events = new ArrayList<>();
        this.nextId = 1;
        loadEvents();
    }

    public void loadEvents() {
        events = FileHandler.loadEvents();
        if (!events.isEmpty()) {
            int maxId = events.stream()
                .mapToInt(e -> Integer.parseInt(e.getId()))
                .max()
                .orElse(0);
            nextId = maxId + 1;
        }
    }

    public void saveEvents() {
        FileHandler.saveEvents(events);
    }

    public Event createEvent(String nome, String endereco, EventCategory categoria, LocalDateTime horario, String descricao) {
        String id = String.valueOf(nextId++);
        Event event = new Event(id, nome, endereco, categoria, horario, descricao);
        events.add(event);
        saveEvents();
        return event;
    }

    public List<Event> getAllEvents() {
        return new ArrayList<>(events);
    }

    public List<Event> getFutureEvents() {
        return events.stream()
            .filter(Event::isFuture)
            .sorted(Comparator.comparing(Event::getHorario))
            .collect(Collectors.toList());
    }

    public List<Event> getHappeningNowEvents() {
        return events.stream()
            .filter(Event::isHappeningNow)
            .collect(Collectors.toList());
    }

    public List<Event> getPastEvents() {
        return events.stream()
            .filter(Event::hasOccurred)
            .sorted(Comparator.comparing(Event::getHorario).reversed())
            .collect(Collectors.toList());
    }

    public Event getEventById(String id) {
        return events.stream()
            .filter(e -> e.getId().equals(id))
            .findFirst()
            .orElse(null);
    }

    public void confirmParticipation(String eventId, String userId) {
        Event event = getEventById(eventId);
        if (event != null) {
            event.addParticipante(userId);
            saveEvents();
        }
    }

    public void cancelParticipation(String eventId, String userId) {
        Event event = getEventById(eventId);
        if (event != null) {
            event.removeParticipante(userId);
            saveEvents();
        }
    }

    public List<Event> getUserEvents(String userId) {
        return events.stream()
            .filter(e -> e.isParticipating(userId))
            .sorted(Comparator.comparing(Event::getHorario))
            .collect(Collectors.toList());
    }

    public List<Event> getUserFutureEvents(String userId) {
        return events.stream()
            .filter(e -> e.isParticipating(userId) && e.isFuture())
            .sorted(Comparator.comparing(Event::getHorario))
            .collect(Collectors.toList());
    }
}
