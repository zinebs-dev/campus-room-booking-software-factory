package edu.campus.booking;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApplicationClassTest {

	@Test
	void applicationClassIsPresent() {
		assertEquals("BookingApplication", BookingApplication.class.getSimpleName());
	}

}
