package pl.wsb.ewydarzenia.reservation.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.ewydarzenia.reservation.application.ReservationNotFoundException;

/** Wspólna obsługa błędów API: odpowiedź ProblemDetail (pola status, title, detail). */
@RestControllerAdvice
public class ApiErrors {

    @ExceptionHandler(ReservationNotFoundException.class)
    public ProblemDetail notFound(ReservationNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }
}
