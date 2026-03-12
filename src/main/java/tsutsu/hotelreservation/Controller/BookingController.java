package tsutsu.hotelreservation.Controller;

import tsutsu.hotelreservation.Dto.CreateBookingRequest;
import tsutsu.hotelreservation.Model.Booking;
import tsutsu.hotelreservation.Service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/booking")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    public ResponseEntity<List<Booking>> getBookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }

    @PostMapping
    public ResponseEntity<List<Booking>> createBookings(
            @Valid @RequestBody List<CreateBookingRequest> requests
    ) {
        return ResponseEntity.ok(bookingService.createBookings(requests));
    }
}