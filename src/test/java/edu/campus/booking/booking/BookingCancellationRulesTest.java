package edu.campus.booking.booking;

import java.time.Duration;
import java.time.Instant;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BookingCancellationRulesTest {

	private static final Instant START = Instant.parse("2026-01-16T10:00:00Z");

	private static final Instant END = Instant.parse("2026-01-16T11:00:00Z");

	@Test
	void bookingCanBeCancelledBeforeItsStart() {
		assertTrue(BookingRules.canCancel(END, false, START.minus(Duration.ofMinutes(30))),
			() -> "A Booking may be cancelled before it starts");
	}

	@Test
	void bookingCanBeCancelledAfterItsStartButBeforeItsEnd() {
		assertTrue(BookingRules.canCancel(END, false, START.plus(Duration.ofMinutes(30))),
			() -> "A Booking may be cancelled after it has started, until its end");
	}

	@Test
	void bookingCannotBeCancelledAtItsEnd() {
		assertFalse(BookingRules.canCancel(END, false, END),
			() -> "A Booking may not be cancelled at its scheduled end");
	}

	@Test
	void bookingCannotBeCancelledAfterItsEnd() {
		assertFalse(BookingRules.canCancel(END, false, END.plusSeconds(1)),
			() -> "A Booking may not be cancelled after its scheduled end");
	}

	@Test
	void unCancelledBookingWhoseEndHasPassedIsEnded() {
		assertTrue(BookingRules.isEnded(END, false, END.plusSeconds(1)),
			() -> "An un-cancelled Booking whose end has passed is an Ended booking");
	}

	@Test
	void unCancelledBookingAtItsEndIsEnded() {
		assertTrue(BookingRules.isEnded(END, false, END),
			() -> "An un-cancelled Booking at its scheduled end is an Ended booking");
	}

	@Test
	void bookingBeforeItsEndIsNotEnded() {
		assertFalse(BookingRules.isEnded(END, false, END.minusSeconds(1)),
			() -> "A Booking before its end is not an Ended booking");
	}

	@Test
	void cancelledBookingCannotBeCancelledAgain() {
		assertFalse(BookingRules.canCancel(END, true, START),
			() -> "A Cancelled booking cannot be cancelled again");
	}

	@Test
	void cancelledBookingIsNotEnded() {
		assertFalse(BookingRules.isEnded(END, true, END.plusSeconds(1)),
			() -> "A Cancelled booking is not an Ended booking");
	}

}
