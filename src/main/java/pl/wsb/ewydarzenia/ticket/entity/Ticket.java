package pl.wsb.ewydarzenia.ticket.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import pl.wsb.ewydarzenia.reservation.entity.Reservation;

import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "ticket", uniqueConstraints = @UniqueConstraint(columnNames = {"reservation_id", "seat_number"}))
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code", nullable = false, unique = true, length = 32)
    private String code;

    @Column(name = "seat_number", nullable = false)
    private Integer seatNumber;

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "reservation_id", nullable = false)
    private Reservation reservation;

    protected Ticket() {
    }

    public Ticket(String code, Integer seatNumber, BigDecimal price, Reservation reservation) {
        this.code = code;
        this.seatNumber = seatNumber;
        this.price = price;
        this.reservation = Objects.requireNonNull(reservation);
        reservation.addTicket(this);
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public Integer getSeatNumber() {
        return seatNumber;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Reservation getReservation() {
        return reservation;
    }
}
