package pl.wsb.ewydarzenia.event.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.ewydarzenia.event.entity.Event;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1EventRepositoryTest {

    @Autowired
    private EventRepository events;

    @Test
    @Sql("/sql/p1.sql")
    @DisplayName("P1 Jakie wydarzenia odbywają się w obiektach w podanym mieście? Od najbliższego terminu.")
    void p1EventsInCity() {
        List<Event> found = events.findByVenue_Address_CityOrderByStartsAtAsc("Wrocław");

        assertThat(found).extracting(Event::getTitle).containsExactly(
                "Koncert jazzowy na Rynku",
                "Konferencja Backend Days",
                "Warsztaty fotografii mobilnej",
                "Bieg Mikołajkowy 5 km");
        assertThat(events.findByVenue_Address_CityOrderByStartsAtAsc("Kraków"))
                .extracting(Event::getTitle)
                .containsExactly("Koncert rockowy w Krakowie");
    }
}
