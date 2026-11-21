package pl.wsb.ewydarzenia.event.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import pl.wsb.ewydarzenia.organizer.entity.Organizer;
import pl.wsb.ewydarzenia.reservation.entity.Reservation;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Wydarzenie przypisane do organizatora.
 */
@Entity
@Table(name = "event")
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", nullable = false, unique = true, length = 120)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false, length = 20)
    private EventCategory category;

    @Column(name = "starts_at", nullable = false)
    private LocalDateTime startsAt;

    @Column(name = "capacity", nullable = false)
    private Integer capacity;

    @Column(name = "ticket_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal ticketPrice;

    @Embedded
    private Venue venue;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "organizer_id", nullable = false)
    private Organizer organizer;

    @OneToMany(mappedBy = "event", fetch = FetchType.LAZY)
    private List<Reservation> reservations = new ArrayList<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "event_event_tag",
            joinColumns = @JoinColumn(name = "event_id", nullable = false),
            inverseJoinColumns = @JoinColumn(name = "event_tag_id", nullable = false))
    private Set<EventTag> tags = new HashSet<>();

    protected Event() {
    }

    public Event(String title, EventCategory category, LocalDateTime startsAt, Integer capacity,
                 BigDecimal ticketPrice, Venue venue, Organizer organizer) {
        this.title = title;
        this.category = category;
        this.startsAt = startsAt;
        this.capacity = capacity;
        this.ticketPrice = ticketPrice;
        this.venue = venue;
        this.organizer = Objects.requireNonNull(organizer);
        organizer.addEvent(this);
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

    public Venue getVenue() {
        return venue;
    }

    public Organizer getOrganizer() {
        return organizer;
    }

    public List<Reservation> getReservations() {
        return Collections.unmodifiableList(reservations);
    }

    public void addReservation(Reservation reservation) {
        Event reservedEvent = reservation.getEvent();
        if (reservedEvent != this && (id == null || !id.equals(reservedEvent.getId()))) {
            throw new IllegalArgumentException("Rezerwacja należy do innego wydarzenia");
        }
        if (!reservations.contains(reservation)) {
            reservations.add(reservation);
        }
    }

    public Set<EventTag> getTags() {
        return Collections.unmodifiableSet(tags);
    }

    public void addTag(EventTag tag) {
        tags.add(Objects.requireNonNull(tag));
    }

    public void removeTag(EventTag tag) {
        tags.remove(tag);
    }
}
