package tsutsu.hotelreservation.Service;

import tsutsu.hotelreservation.Dto.CreateBookingRequest;
import tsutsu.hotelreservation.Exception.BookingConflicException;
import tsutsu.hotelreservation.Model.Booking;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookingService {

    private final List<Booking> bookings = new ArrayList<>();

    public List<Booking> getAllBookings() {
        return bookings;
    }

    public List<Booking> createBookings(List<CreateBookingRequest> requests) {
        for (CreateBookingRequest request : requests) {
            boolean alreadyBooked = bookings.stream().anyMatch(booking ->
                    booking.getRoomNumber().equals(request.getRoomNumber())
                            && booking.getBookingDate().equals(request.getBookingDate())
            );

            if (alreadyBooked) {
                throw new BookingConflicException(
                        "Room " + request.getRoomNumber() +
                                " is not available for date " + request.getBookingDate()
                );
            }

            Booking booking = new Booking(
                    request.getCustomerName(),
                    request.getCustomerPhone(),
                    request.getCustomerEmail(),
                    request.getRoomNumber(),
                    request.getRoomDescription(),
                    request.getBookingDate()
            );

            bookings.add(booking);
        }

        return bookings;
    }
}