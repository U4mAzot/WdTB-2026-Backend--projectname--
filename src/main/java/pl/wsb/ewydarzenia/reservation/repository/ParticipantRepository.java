package pl.wsb.ewydarzenia.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.ewydarzenia.reservation.entity.Participant;
import pl.wsb.ewydarzenia.reservation.entity.ReservationStatus;

import java.util.List;

public interface ParticipantRepository extends JpaRepository<Participant, Long> {

    @Query("""
            select distinct p
            from Reservation r join r.participant p
            where r.status = :status
            order by p.fullName
            """)
    List<Participant> participantsWithStatus(@Param("status") ReservationStatus status);
}
