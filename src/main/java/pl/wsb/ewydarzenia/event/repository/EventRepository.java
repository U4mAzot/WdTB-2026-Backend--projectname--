package pl.wsb.ewydarzenia.event.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.ewydarzenia.event.entity.Event;

import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {

    List<Event> findByVenue_Address_CityOrderByStartsAtAsc(String city);
}
