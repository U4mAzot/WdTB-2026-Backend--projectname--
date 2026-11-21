package pl.wsb.ewydarzenia.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.ewydarzenia.reservation.entity.Reservation;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByEvent_Title(String title);
}
