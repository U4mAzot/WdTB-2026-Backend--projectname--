package pl.wsb.ewydarzenia.reservation.dto;

import pl.wsb.ewydarzenia.reservation.entity.Participant;

public record ParticipantResponseDTO(Long id, String fullName, String email, String phone) {

    public static ParticipantResponseDTO from(Participant participant) {
        return new ParticipantResponseDTO(participant.getId(), participant.getFullName(),
                participant.getEmail(), participant.getPhone());
    }
}
