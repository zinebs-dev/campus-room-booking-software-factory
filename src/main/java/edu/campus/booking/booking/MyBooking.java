package edu.campus.booking.booking;

import java.time.LocalDate;

public record MyBooking(long id, String roomName, String building, int capacity, String equipment, LocalDate date,
		String start, String end, boolean cancelled, boolean ended, boolean cancellable) {

	public String getTimeRange() {
		return start + "-" + end;
	}

	public String getStatus() {
		if (cancelled) {
			return "Cancelled booking";
		}
		if (ended) {
			return "Ended booking";
		}
		return "Upcoming booking";
	}

}
