package tsutsu.hotelreservation.Exception;

public class BookingConflicException extends RuntimeException {

    public BookingConflicException(String message) {
        super(message);
    }
}