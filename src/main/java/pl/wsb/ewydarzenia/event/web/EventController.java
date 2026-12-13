package pl.wsb.ewydarzenia.event.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.ewydarzenia.event.application.EventService;
import pl.wsb.ewydarzenia.event.dto.EventResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService service;

    public EventController(EventService service) {
        this.service = service;
    }

    @GetMapping("/search")
    public List<EventResponseDTO> byCity(@RequestParam String city) {
        return service.byCity(city);
    }
}
