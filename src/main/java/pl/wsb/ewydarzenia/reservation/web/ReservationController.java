package pl.wsb.ewydarzenia.reservation.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.ewydarzenia.reservation.application.ReservationService;
import pl.wsb.ewydarzenia.reservation.dto.EventLoadResponseDTO;
import pl.wsb.ewydarzenia.reservation.dto.ReservationResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService service;

    public ReservationController(ReservationService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ReservationResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    @GetMapping("/event-load")
    public List<EventLoadResponseDTO> eventLoad() {
        return service.eventLoad();
    }
}
