package edu.campus.booking.booking;

import edu.campus.booking.room.Room;
import edu.campus.booking.user.User;
import java.time.Instant;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

	private final BookingRepository bookings;

	public BookingService(BookingRepository bookings) {
		this.bookings = bookings;
	}

	public Booking createBooking(User booker, Room room, Instant start, Instant end) {
		return bookings.save(new Booking(booker, room, start, end));
	}

}
