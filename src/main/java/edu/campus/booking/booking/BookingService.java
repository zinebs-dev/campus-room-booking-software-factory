package edu.campus.booking.booking;

import edu.campus.booking.room.Room;
import edu.campus.booking.room.RoomRepository;
import edu.campus.booking.user.User;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookingService {

	private final BookingRepository bookings;
	private final RoomRepository rooms;
	private final ZoneId campusTimezone;
	private final Clock clock;

	public BookingService(BookingRepository bookings, RoomRepository rooms, ZoneId campusTimezone, Clock clock) {
		this.bookings = bookings;
		this.rooms = rooms;
		this.campusTimezone = campusTimezone;
		this.clock = clock;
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

	@Transactional
	public Booking cancelBooking(User currentUser, long bookingId) {
		Booking booking = bookings.findById(bookingId)
			.orElseThrow(() -> new CancelBookingException("Booking not found."));
		if (!booking.getUser().getId().equals(currentUser.getId())) {
			throw new CancelBookingException("Only the booker can cancel this Booking.");
		}
		if (booking.isCancelled()) {
			throw new CancelBookingException("A Cancelled booking cannot be cancelled again.");
		}
		if (BookingRules.isEnded(booking.getEnd(), booking.isCancelled(), clock.instant())) {
			throw new CancelBookingException("An Ended booking cannot be cancelled.");
		}
		booking.cancel();
		return booking;
	}

}
