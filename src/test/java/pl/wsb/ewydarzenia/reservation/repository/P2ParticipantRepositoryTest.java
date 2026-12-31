package pl.wsb.ewydarzenia.reservation.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.ewydarzenia.reservation.entity.Participant;
import pl.wsb.ewydarzenia.reservation.entity.ReservationStatus;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2ParticipantRepositoryTest {

    @Autowired
    private ParticipantRepository participants;

    @Test
    @DisplayName("P2 Którzy uczestnicy mają co najmniej jedną rezerwację o podanym statusie (np. CONFIRMED)? Każdy uczestnik tylko raz.")
    void p2ParticipantsWithStatus() {
        List<Participant> confirmed = participants.participantsWithStatus(ReservationStatus.CONFIRMED);

        // Marek Lis ma dwie potwierdzone rezerwacje, a na liście jest raz
        assertThat(confirmed).extracting(Participant::getFullName)
                .containsExactly("Karolina Wójcik", "Marek Lis");
        assertThat(participants.participantsWithStatus(ReservationStatus.CANCELLED))
                .extracting(Participant::getFullName)
                .containsExactly("Tomasz Kaczmarek");
    }
}
