package pl.wsb.ewydarzenia.reservation.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import pl.wsb.ewydarzenia.event.entity.Event;
import pl.wsb.ewydarzenia.ticket.entity.Ticket;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Rezerwacja miejsc na wydarzenie.
 */
@Entity
@Table(name = "reservation")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "customer_name", nullable = false, length = 80)
    private String customerName;

    @Column(name = "customer_email", nullable = false, length = 120)
    private String customerEmail;

    @Column(name = "seats", nullable = false)
    private Integer seats;

    @Column(name = "reserved_at", nullable = false)
    private LocalDateTime reservedAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private ReservationStatus status;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @OneToMany(mappedBy = "reservation", fetch = FetchType.LAZY)
    private List<Ticket> tickets = new ArrayList<>();

    protected Reservation() {
    }

    public Reservation(String customerName, String customerEmail, Integer seats, LocalDateTime reservedAt,
                       ReservationStatus status, Event event) {
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.seats = seats;
        this.reservedAt = reservedAt;
        this.status = status;
        this.event = Objects.requireNonNull(event);
        event.addReservation(this);
    }

    public Long getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public Integer getSeats() {
        return seats;
    }

    public LocalDateTime getReservedAt() {
        return reservedAt;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public Event getEvent() {
        return event;
    }

    public List<Ticket> getTickets() {
        return Collections.unmodifiableList(tickets);
    }

    public void addTicket(Ticket ticket) {
        Reservation ticketReservation = ticket.getReservation();
        if (ticketReservation != this && (id == null || !id.equals(ticketReservation.getId()))) {
            throw new IllegalArgumentException("Bilet należy do innej rezerwacji");
        }
        if (!tickets.contains(ticket)) {
            tickets.add(ticket);
        }
    }
}
