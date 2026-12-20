package edu.campus.booking;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

@TestConfiguration
public class FixedClockTestConfiguration {

	public static final Instant FIXED_NOW = Instant.parse("2026-01-15T23:30:00Z");

	@Bean
	@Primary
	public Clock fixedClock(@Value("${campus.timezone}") String campusTimezone) {
		return Clock.fixed(FIXED_NOW, ZoneId.of(campusTimezone));
	}

}
