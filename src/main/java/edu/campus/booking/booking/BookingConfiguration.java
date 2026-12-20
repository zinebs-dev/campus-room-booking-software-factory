package edu.campus.booking.booking;

import java.time.Clock;
import java.time.ZoneId;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(BookingProperties.class)
public class BookingConfiguration {

	@Bean
	public ZoneId campusTimezone(@Value("${campus.timezone}") String campusTimezone) {
		return ZoneId.of(campusTimezone);
	}

	@Bean
	@ConditionalOnMissingBean
	public Clock clock(ZoneId campusTimezone) {
		return Clock.system(campusTimezone);
	}

}
