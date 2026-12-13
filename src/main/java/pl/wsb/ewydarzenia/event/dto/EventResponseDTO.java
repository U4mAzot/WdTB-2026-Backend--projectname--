package pl.wsb.ewydarzenia.event.dto;

import pl.wsb.ewydarzenia.event.entity.Event;
import pl.wsb.ewydarzenia.event.entity.EventCategory;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/** DTO odpowiedzi: wydarzenie widziane przez klienta API, bez encji i jej relacji. */
public class EventResponseDTO {

    private final Long id;
    private final String title;
    private final EventCategory category;
    private final LocalDateTime startsAt;
    private final Integer capacity;
    private final BigDecimal ticketPrice;
    private final String venue;
    private final String city;
    private final String organizer;

    public EventResponseDTO(Long id, String title, EventCategory category, LocalDateTime startsAt,
                            Integer capacity, BigDecimal ticketPrice, String venue, String city, String organizer) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.startsAt = startsAt;
        this.capacity = capacity;
        this.ticketPrice = ticketPrice;
        this.venue = venue;
        this.city = city;
        this.organizer = organizer;
    }

    public static EventResponseDTO from(Event event) {
        return new EventResponseDTO(
                event.getId(),
                event.getTitle(),
                event.getCategory(),
                event.getStartsAt(),
                event.getCapacity(),
                event.getTicketPrice(),
                event.getVenue().getName(),
                event.getVenue().getCity(),
                event.getOrganizer().getName());
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public EventCategory getCategory() {
        return category;
    }

    public LocalDateTime getStartsAt() {
        return startsAt;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public BigDecimal getTicketPrice() {
        return ticketPrice;
    }

    public String getVenue() {
        return venue;
    }

    public String getCity() {
        return city;
    }

    public String getOrganizer() {
        return organizer;
    }
}
