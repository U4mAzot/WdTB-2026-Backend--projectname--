package pl.wsb.ewydarzenia.event.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.ewydarzenia.event.entity.Venue;

public interface VenueRepository extends JpaRepository<Venue, Long> {
}
