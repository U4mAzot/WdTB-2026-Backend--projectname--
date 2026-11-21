package pl.wsb.ewydarzenia.reservation.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.ewydarzenia.reservation.entity.Reservation;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = "spring.datasource.url=jdbc:h2:mem:reservation-repository;DATABASE_TO_LOWER=TRUE")
class ReservationRepositoryTest {

    @Autowired
    private ReservationRepository reservations;

    @Autowired
    private TestRestTemplate client;

    @Test
    @Transactional
    void findsReservationsForTheExactEventTitle() {
        assertThat(reservations.findByEvent_Title("Koncert jazzowy na Rynku"))
                .extracting(Reservation::getCustomerEmail)
                .containsExactly("marek.lis@example.com");
        assertThat(reservations.findByEvent_Title("Konferencja Backend Days"))
                .extracting(Reservation::getCustomerEmail)
                .containsExactly("k.wojcik@example.com");
        assertThat(reservations.findByEvent_Title("Koncert jazzowy")).isEmpty();
    }

    @Test
    @Transactional
    void eachSeededReservationHasOneTicketPerSeat() {
        assertThat(reservations.findAll()).hasSizeGreaterThanOrEqualTo(3)
                .allSatisfy(reservation -> assertThat(reservation.getTickets()).hasSize(reservation.getSeats()));
    }

    @Test
    void servesTheProjectPage() {
        var response = client.getForEntity("/", String.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("ewydarzenia.pl", "LAB 03");
    }
}
