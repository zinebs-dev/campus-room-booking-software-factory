package edu.campus.booking.booking;

import edu.campus.booking.room.Room;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class DoubleBookingException extends RuntimeException {

	private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm");

	public DoubleBookingException(Room room, Booking occupying, ZoneId campusTimezone) {
		super("Double booking: " + room.getName() + " is Occupied during "
				+ TIME_FORMAT.format(occupying.getStart().atZone(campusTimezone)) + "-"
				+ TIME_FORMAT.format(occupying.getEnd().atZone(campusTimezone)) + " on "
				+ occupying.dateIn(campusTimezone) + ".");
	}

}
