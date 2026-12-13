package pl.wsb.ewydarzenia.reservation.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.ewydarzenia.reservation.dto.EventLoadResponseDTO;
import pl.wsb.ewydarzenia.reservation.dto.ReservationResponseDTO;
import pl.wsb.ewydarzenia.reservation.repository.ReservationRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ReservationService {

    private final ReservationRepository reservations;

    public ReservationService(ReservationRepository reservations) {
        this.reservations = reservations;
    }

    /** GET /api/reservations/{id}: jedna rezerwacja albo 404. */
    public ReservationResponseDTO byId(Long id) {
        return reservations.findById(id)
                .map(ReservationResponseDTO::from)
                .orElseThrow(() -> new ReservationNotFoundException(id));
    }

    /** GET /api/reservations/event-load: raport P3 z LAB 04 (GROUP BY po wydarzeniu). */
    public List<EventLoadResponseDTO> eventLoad() {
        return reservations.eventLoad().stream()
                .map(EventLoadResponseDTO::from)
                .toList();
    }
}
