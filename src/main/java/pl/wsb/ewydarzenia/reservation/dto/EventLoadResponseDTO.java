package pl.wsb.ewydarzenia.reservation.dto;

import pl.wsb.ewydarzenia.reservation.repository.EventLoad;

/** Wiersz raportu P3: ile rezerwacji i miejsc ma każde wydarzenie. */
public class EventLoadResponseDTO {

    private final String title;
    private final long reservations;
    private final long seats;

    public EventLoadResponseDTO(String title, long reservations, long seats) {
        this.title = title;
        this.reservations = reservations;
        this.seats = seats;
    }

    public static EventLoadResponseDTO from(EventLoad row) {
        return new EventLoadResponseDTO(
                row.getTitle(),
                row.getReservations(),
                row.getSeats() == null ? 0 : row.getSeats());
    }

    public String getTitle() { return title; }
    public long getReservations() { return reservations; }
    public long getSeats() { return seats; }
}
