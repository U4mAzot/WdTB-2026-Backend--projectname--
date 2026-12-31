package pl.wsb.ewydarzenia.event.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.ewydarzenia.event.dto.EventResponseDTO;
import pl.wsb.ewydarzenia.event.repository.EventRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class EventService {

    private final EventRepository events;

    public EventService(EventRepository events) {
        this.events = events;
    }

    public List<EventResponseDTO> byCity(String city) {
        return events.findByVenue_Address_CityOrderByStartsAtAsc(city).stream()
                .map(EventResponseDTO::from)
                .toList();
    }
}
