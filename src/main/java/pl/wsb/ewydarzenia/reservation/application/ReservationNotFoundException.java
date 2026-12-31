package pl.wsb.ewydarzenia.reservation.application;

public class ReservationNotFoundException extends RuntimeException {

    public ReservationNotFoundException(Long id) {
        super("Nie ma rezerwacji o id " + id);
    }
}
