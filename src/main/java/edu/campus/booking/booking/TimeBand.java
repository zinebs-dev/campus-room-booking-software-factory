package edu.campus.booking.booking;

public record TimeBand(String start, String end) {

	public String text() {
		return start + "-" + end;
	}

}
