package edu.campus.booking.booking;

import edu.campus.booking.room.Room;
import edu.campus.booking.room.RoomRepository;
import edu.campus.booking.user.User;
import java.time.Instant;
import java.time.ZoneId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookingService {

	private final BookingRepository bookings;
	private final RoomRepository rooms;
	private final ZoneId campusTimezone;

	public BookingService(BookingRepository bookings, RoomRepository rooms, ZoneId campusTimezone) {
		this.bookings = bookings;
		this.rooms = rooms;
		this.campusTimezone = campusTimezone;
	}

	@Transactional
	public Booking createBooking(User booker, Room room, Instant start, Instant end) {
		Room lockedRoom = rooms.findByIdForUpdate(room.getId()).orElseThrow();
		Booking occupying = bookings.findByRoomIdAndCancelledFalseOrderByStartAsc(lockedRoom.getId())
			.stream()
			.filter(existing -> BookingRules.overlaps(existing, start, end))
			.findFirst()
			.orElse(null);
		if (occupying != null) {
			throw new DoubleBookingException(lockedRoom, occupying, campusTimezone);
		}
		return bookings.save(new Booking(booker, lockedRoom, start, end));
	}

}
