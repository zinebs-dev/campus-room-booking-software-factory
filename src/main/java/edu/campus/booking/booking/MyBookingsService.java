package edu.campus.booking.booking;

import edu.campus.booking.room.Room;
import edu.campus.booking.user.User;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MyBookingsService {

	private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm");

	private final BookingRepository bookings;
	private final Clock clock;
	private final ZoneId campusTimezone;

	public MyBookingsService(BookingRepository bookings, Clock clock, ZoneId campusTimezone) {
		this.bookings = bookings;
		this.clock = clock;
		this.campusTimezone = campusTimezone;
	}

	@Transactional(readOnly = true)
	public MyBookings forUser(User currentUser) {
		Instant now = clock.instant();
		List<MyBooking> ownBookings = bookings.findByUserIdOrderByStartAsc(currentUser.getId())
			.stream()
			.map(booking -> toMyBooking(booking, now))
			.toList();
		List<MyBooking> upcoming = ownBookings.stream().filter(MyBooking::cancellable).toList();
		List<MyBooking> past = ownBookings.stream().filter(booking -> !booking.cancellable()).toList();
		return new MyBookings(upcoming, past);
	}

	private MyBooking toMyBooking(Booking booking, Instant now) {
		Room room = booking.getRoom();
		boolean cancelled = booking.isCancelled();
		boolean ended = BookingRules.isEnded(booking.getEnd(), cancelled, now);
		boolean cancellable = BookingRules.canCancel(booking.getEnd(), cancelled, now);
		return new MyBooking(booking.getId(), room.getName(), room.getBuilding(), room.getCapacity(),
				room.getEquipment(), booking.dateIn(campusTimezone),
				TIME_FORMAT.format(booking.getStart().atZone(campusTimezone)),
				TIME_FORMAT.format(booking.getEnd().atZone(campusTimezone)), cancelled, ended, cancellable);
	}

}
