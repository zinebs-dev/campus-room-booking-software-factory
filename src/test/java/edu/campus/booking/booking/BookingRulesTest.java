package edu.campus.booking.booking;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Optional;
import java.util.Properties;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BookingRulesTest {

	private static final ZoneId CAMPUS_TIMEZONE = ZoneId.of("Africa/Casablanca");

	private static final LocalDate TODAY = LocalDate.of(2026, 1, 16);

	private static final Instant FIXED_NOW = ZonedDateTime.of(TODAY, LocalTime.of(9, 0), CAMPUS_TIMEZONE).toInstant();

	private static final Duration GRID_STEP = Duration.ofMinutes(30);

	private final Properties configuration = loadConfiguration();

	private final Duration minimumDuration = Duration.ofMinutes(
		Long.parseLong(configuration.getProperty("booking.min-duration-minutes")));

	private final Duration maximumDuration = Duration.ofMinutes(
		Long.parseLong(configuration.getProperty("booking.max-duration-minutes")));

	private final int horizonDays = Integer.parseInt(configuration.getProperty("booking.horizon-days"));

	private final BookingRules rules = new BookingRules(
		Clock.fixed(FIXED_NOW, CAMPUS_TIMEZONE),
		CAMPUS_TIMEZONE,
		minimumDuration,
		maximumDuration,
		horizonDays);

	@Test
	void campusTimezoneIsConfiguredAsAfricaCasablanca() {
		assertEquals("Africa/Casablanca", configuration.getProperty("campus.timezone"));
	}

	@Test
	void offGridStartIsRefused() {
		LocalDateTime start = LocalDateTime.of(TODAY.plusDays(1), LocalTime.of(10, 15));
		assertRefused(start, start.plus(GRID_STEP));
	}

	@Test
	void offGridEndIsRefused() {
		LocalDateTime start = LocalDateTime.of(TODAY.plusDays(1), LocalTime.of(10, 0));
		assertRefused(start, start.plus(GRID_STEP).plusMinutes(15));
	}

	@Test
	void bookingAtMinimumDurationIsAccepted() {
		LocalDateTime start = LocalDateTime.of(TODAY.plusDays(1), LocalTime.of(10, 0));
		assertAccepted(start, start.plus(minimumDuration));
	}

	@Test
	void bookingBelowMinimumDurationIsRefused() {
		LocalDateTime start = LocalDateTime.of(TODAY.plusDays(1), LocalTime.of(10, 0));
		assertRefused(start, start.plus(minimumDuration).minus(GRID_STEP));
	}

	@Test
	void bookingAtMaximumDurationIsAccepted() {
		LocalDateTime start = LocalDateTime.of(TODAY.plusDays(1), LocalTime.of(10, 0));
		assertAccepted(start, start.plus(maximumDuration));
	}

	@Test
	void bookingAboveMaximumDurationIsRefused() {
		LocalDateTime start = LocalDateTime.of(TODAY.plusDays(1), LocalTime.of(10, 0));
		Optional<String> refusal = rules.validate(start, start.plus(maximumDuration).plus(GRID_STEP));
		assertTrue(refusal.isPresent(), () -> "A Booking above the Duration limit must be refused");
		assertTrue(refusal.get().contains("Duration limit"),
			() -> "Refusal should name the Duration limit: " + refusal.get());
	}

	@Test
	void startAtNowIsRefused() {
		LocalDateTime now = LocalDateTime.of(TODAY, LocalTime.of(9, 0));
		assertRefused(now, now.plus(minimumDuration));
	}

	@Test
	void startInThePastIsRefused() {
		LocalDateTime start = LocalDateTime.of(TODAY, LocalTime.of(8, 30));
		assertRefused(start, start.plus(minimumDuration));
	}

	@Test
	void startStrictlyInTheFutureIsAccepted() {
		LocalDateTime start = LocalDateTime.of(TODAY, LocalTime.of(9, 30));
		assertAccepted(start, start.plus(minimumDuration));
	}

	@Test
	void startOnLastHorizonDateIsAccepted() {
		LocalDateTime start = LocalDateTime.of(TODAY.plusDays(horizonDays), LocalTime.of(10, 0));
		assertAccepted(start, start.plus(minimumDuration));
	}

	@Test
	void startOneDayBeyondHorizonIsRefused() {
		LocalDateTime start = LocalDateTime.of(TODAY.plusDays(horizonDays + 1L), LocalTime.of(10, 0));
		Optional<String> refusal = rules.validate(start, start.plus(minimumDuration));
		assertTrue(refusal.isPresent(), () -> "A start beyond the Booking horizon must be refused");
		assertTrue(refusal.get().contains("Booking horizon"),
			() -> "Refusal should name the Booking horizon: " + refusal.get());
	}

	@Test
	void overlappingIntervalsAreADoubleBooking() {
		Instant existingStart = Instant.parse("2026-01-17T10:00:00Z");
		Instant existingEnd = Instant.parse("2026-01-17T11:00:00Z");
		Instant requestedStart = Instant.parse("2026-01-17T10:30:00Z");
		Instant requestedEnd = Instant.parse("2026-01-17T11:30:00Z");

		assertTrue(BookingRules.overlaps(requestedStart, requestedEnd, existingStart, existingEnd),
			() -> "Intervals that each start before the other ends must overlap");
	}

	@Test
	void bookingStartingAsAnotherEndsIsNotADoubleBooking() {
		Instant existingStart = Instant.parse("2026-01-17T10:00:00Z");
		Instant existingEnd = Instant.parse("2026-01-17T11:00:00Z");
		Instant requestedStart = Instant.parse("2026-01-17T11:00:00Z");
		Instant requestedEnd = Instant.parse("2026-01-17T12:00:00Z");

		assertFalse(BookingRules.overlaps(requestedStart, requestedEnd, existingStart, existingEnd),
			() -> "A Booking starting exactly as another ends must not overlap");
	}

	@Test
	void cancelledBookingIsIgnoredByOverlapPredicate() {
		Instant existingStart = Instant.parse("2026-01-17T10:00:00Z");
		Instant existingEnd = Instant.parse("2026-01-17T11:00:00Z");
		Instant requestedStart = Instant.parse("2026-01-17T10:30:00Z");
		Instant requestedEnd = Instant.parse("2026-01-17T11:30:00Z");

		assertFalse(BookingRules.overlaps(requestedStart, requestedEnd, existingStart, existingEnd, true),
			() -> "A Cancelled booking must be ignored by the overlap predicate");
	}

	@Test
	void intervalEndingAfterMidnightIsRefused() {
		LocalDateTime start = LocalDateTime.of(TODAY.plusDays(1), LocalTime.of(23, 30));
		LocalDateTime end = start.toLocalDate().plusDays(1).atTime(0, 30);
		Optional<String> refusal = rules.validate(start, end);
		assertTrue(refusal.isPresent(), () -> "A Booking ending after midnight must be refused");
		assertTrue(refusal.get().toLowerCase().contains("midnight"),
			() -> "Refusal should name midnight: " + refusal.get());
	}

	private void assertAccepted(LocalDateTime start, LocalDateTime end) {
		Optional<String> refusal = rules.validate(start, end);
		assertTrue(refusal.isEmpty(),
			() -> "Expected Booking " + start + " to " + end + " to be accepted, but refused: " + refusal.orElse(""));
	}

	private void assertRefused(LocalDateTime start, LocalDateTime end) {
		assertTrue(rules.validate(start, end).isPresent(),
			() -> "Expected Booking " + start + " to " + end + " to be refused");
	}

	private static Properties loadConfiguration() {
		Properties properties = new Properties();
		load(properties, "application.properties");
		load(properties, "application-test.properties");
		return properties;
	}

	private static void load(Properties properties, String resource) {
		try (InputStream input = BookingRulesTest.class.getClassLoader().getResourceAsStream(resource)) {
			if (input != null) {
				properties.load(input);
			}
		}
		catch (IOException ex) {
			throw new UncheckedIOException(ex);
		}
	}

}
