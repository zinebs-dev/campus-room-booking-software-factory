package edu.campus.booking.booking;

import edu.campus.booking.user.Role;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Optional;

public class BookingRules {

	private static final int GRID_MINUTES = 30;

	private final Clock clock;
	private final ZoneId campusTimezone;
	private final Duration minimumDuration;
	private final Duration maximumDuration;
	private final int horizonDays;

	public BookingRules(Clock clock, ZoneId campusTimezone, Duration minimumDuration, Duration maximumDuration,
			int horizonDays) {
		this.clock = clock;
		this.campusTimezone = campusTimezone;
		this.minimumDuration = minimumDuration;
		this.maximumDuration = maximumDuration;
		this.horizonDays = horizonDays;
	}

	public static boolean overlaps(Instant requestedStart, Instant requestedEnd, Instant existingStart,
			Instant existingEnd) {
		return overlaps(requestedStart, requestedEnd, existingStart, existingEnd, false);
	}

	public static boolean overlaps(Instant requestedStart, Instant requestedEnd, Instant existingStart,
			Instant existingEnd, boolean existingCancelled) {
		if (existingCancelled) {
			return false;
		}
		return requestedStart.isBefore(existingEnd) && existingStart.isBefore(requestedEnd);
	}

	public static boolean overlaps(Booking existing, Instant requestedStart, Instant requestedEnd) {
		return overlaps(requestedStart, requestedEnd, existing.getStart(), existing.getEnd(), existing.isCancelled());
	}

	public static boolean canCancel(Instant end, boolean cancelled, Instant now) {
		return !cancelled && now.isBefore(end);
	}

	public static boolean isEnded(Instant end, boolean cancelled, Instant now) {
		return !cancelled && !now.isBefore(end);
	}

	public static Optional<String> restrictedRoomRefusal(Role role, boolean restrictedRoom) {
		if (restrictedRoom && role != Role.STAFF) {
			return Optional.of("Restricted room: only Staff may book this Room.");
		}
		return Optional.empty();
	}

	public Optional<String> validate(LocalDateTime start, LocalDateTime end) {
		if (!isOnGrid(start) || !isOnGrid(end)) {
			return Optional.of("Start and end must fall on the 30-minute grid.");
		}
		if (!start.toLocalDate().equals(end.toLocalDate())) {
			return Optional.of("A Booking cannot cross midnight.");
		}
		if (!end.isAfter(start)) {
			return Optional.of("The end must be after the start.");
		}
		Duration duration = Duration.between(start, end);
		if (duration.compareTo(minimumDuration) < 0) {
			return Optional.of("Booking duration is below the Duration limit minimum of "
					+ minimumDuration.toMinutes() + " minutes.");
		}
		if (duration.compareTo(maximumDuration) > 0) {
			return Optional.of("Booking duration exceeds the Duration limit maximum of "
					+ maximumDuration.toMinutes() + " minutes.");
		}
		Instant startInstant = start.atZone(campusTimezone).toInstant();
		if (!startInstant.isAfter(clock.instant())) {
			return Optional.of("The start must be strictly in the future.");
		}
		LocalDate today = LocalDate.now(clock.withZone(campusTimezone));
		if (start.toLocalDate().isAfter(today.plusDays(horizonDays))) {
			return Optional.of("The start must be within the Booking horizon of " + horizonDays + " days.");
		}
		return Optional.empty();
	}

	private boolean isOnGrid(LocalDateTime dateTime) {
		return dateTime.getMinute() % GRID_MINUTES == 0
				&& dateTime.getSecond() == 0
				&& dateTime.getNano() == 0;
	}

}
