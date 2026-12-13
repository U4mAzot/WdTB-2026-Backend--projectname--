package pl.wsb.ewydarzenia.reservation.dto;

import java.time.LocalDateTime;
import pl.wsb.ewydarzenia.reservation.entity.Reservation;

public class ReservationResponseDTO {

    private final Long id;
    private final Long participantId;
    private final String participantName;
    private final Long eventId;
    private final String eventTitle;
    private final Integer seats;
    private final LocalDateTime reservedAt;
    private final String status;

    public ReservationResponseDTO(Long id, Long participantId, String participantName, Long eventId,
                                  String eventTitle, Integer seats, LocalDateTime reservedAt, String status) {
        this.id = id;
        this.participantId = participantId;
        this.participantName = participantName;
        this.eventId = eventId;
        this.eventTitle = eventTitle;
        this.seats = seats;
        this.reservedAt = reservedAt;
        this.status = status;
    }

    public static ReservationResponseDTO from(Reservation r) {
        return new ReservationResponseDTO(
                r.getId(),
                r.getParticipant().getId(), r.getParticipant().getFullName(),
                r.getEvent().getId(), r.getEvent().getTitle(),
                r.getSeats(), r.getReservedAt(), r.getStatus().name());
    }

    public Long getId() { return id; }
    public Long getParticipantId() { return participantId; }
    public String getParticipantName() { return participantName; }
    public Long getEventId() { return eventId; }
    public String getEventTitle() { return eventTitle; }
    public Integer getSeats() { return seats; }
    public LocalDateTime getReservedAt() { return reservedAt; }
    public String getStatus() { return status; }
}