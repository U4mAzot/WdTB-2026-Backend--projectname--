package pl.wsb.ewydarzenia.reservation.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3ReservationRepositoryTest {

    @Autowired
    private ReservationRepository reservations;

    @Test
    @DisplayName("P3 Ile rezerwacji i ile zarezerwowanych miejsc przypada na każde wydarzenie? Od największej liczby miejsc.")
    void p3EventLoad() {
        List<EventLoad> rows = reservations.eventLoad();

        assertThat(rows).extracting(EventLoad::getTitle).containsExactly(
                "Konferencja Backend Days",
                "Bieg Mikołajkowy 5 km",
                "Koncert jazzowy na Rynku",
                "Warsztaty fotografii mobilnej");
        assertThat(rows).extracting(EventLoad::getReservations).containsExactly(2L, 1L, 1L, 1L);
        assertThat(rows).extracting(EventLoad::getSeats).containsExactly(5L, 2L, 2L, 1L);
    }
}
