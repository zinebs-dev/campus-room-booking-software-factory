package edu.campus.booking.booking;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Stream;

public record DayViewRange(LocalDate from, LocalDate to) {

	public boolean contains(LocalDate date) {
		return !date.isBefore(from) && !date.isAfter(to);
	}

	public List<LocalDate> dates() {
		return Stream.iterate(from, date -> !date.isAfter(to), date -> date.plusDays(1)).toList();
	}

}
