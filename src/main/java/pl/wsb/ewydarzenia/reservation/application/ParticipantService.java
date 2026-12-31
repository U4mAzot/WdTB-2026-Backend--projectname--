package pl.wsb.ewydarzenia.reservation.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.ewydarzenia.reservation.dto.NewParticipantRequestDTO;
import pl.wsb.ewydarzenia.reservation.dto.ParticipantResponseDTO;
import pl.wsb.ewydarzenia.reservation.entity.Participant;
import pl.wsb.ewydarzenia.reservation.repository.ParticipantRepository;

import java.util.List;

@Service
public class ParticipantService {

    private final ParticipantRepository repository;

    public ParticipantService(ParticipantRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<ParticipantResponseDTO> findAll() {
        return repository.findAll().stream()
                .map(ParticipantResponseDTO::from)
                .toList();
    }

    @Transactional
    public ParticipantResponseDTO create(NewParticipantRequestDTO request) {
        Participant participant = new Participant(request.fullName(), request.email(), request.phone(), null);
        return ParticipantResponseDTO.from(repository.save(participant));
    }
}
