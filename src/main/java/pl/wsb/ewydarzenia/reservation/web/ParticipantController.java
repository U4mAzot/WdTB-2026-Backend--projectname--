package pl.wsb.ewydarzenia.reservation.web;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.ewydarzenia.reservation.application.ParticipantService;
import pl.wsb.ewydarzenia.reservation.dto.NewParticipantRequestDTO;
import pl.wsb.ewydarzenia.reservation.dto.ParticipantResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/api/participants")
public class ParticipantController {

    private final ParticipantService service;

    public ParticipantController(ParticipantService service) {
        this.service = service;
    }

    @GetMapping
    public List<ParticipantResponseDTO> findAll() {
        return service.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ParticipantResponseDTO create(@Valid @RequestBody NewParticipantRequestDTO request) {
        return service.create(request);
    }
}
