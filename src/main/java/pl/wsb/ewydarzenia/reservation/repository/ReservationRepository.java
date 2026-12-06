package pl.wsb.ewydarzenia.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.ewydarzenia.reservation.entity.Reservation;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByEvent_Title(String title);

    @Query("""
            select e.title as title, count(r) as reservations, sum(r.seats) as seats
            from Reservation r join r.event e
            group by e.title
            order by sum(r.seats) desc, e.title
            """)
    List<EventLoad> eventLoad();
}
