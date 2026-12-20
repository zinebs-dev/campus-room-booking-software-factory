package edu.campus.booking.booking;

import edu.campus.booking.FixedClockTestConfiguration;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

@SpringBootTest(properties = { "campus.timezone=UTC", "booking.horizon-days=2" })
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Import(FixedClockTestConfiguration.class)
class DayViewConfigurationHttpTest {

	@Autowired
	MockMvc mockMvc;

	@Test
	void timezoneAndHorizonConfigurationDriveTheDayViewRange() throws Exception {
		MvcResult response = mockMvc.perform(get("/")).andReturn();

		assertEquals(200, response.getResponse().getStatus());
		String page = response.getResponse().getContentAsString(StandardCharsets.UTF_8);
		assertTrue(page.contains("Day view for 2026-01-15"), () -> "UTC date should drive the default date: " + page);
		assertEquals(List.of("2026-01-15", "2026-01-16", "2026-01-17"), pickerDates(page));

		MvcResult refused = mockMvc.perform(get("/").param("date", "2026-01-18")).andReturn();
		assertEquals(400, refused.getResponse().getStatus());
		String body = refused.getResponse().getContentAsString(StandardCharsets.UTF_8);
		assertTrue(body.contains("2026-01-15"));
		assertTrue(body.contains("2026-01-17"));
	}

	private List<String> pickerDates(String page) {
		Matcher matcher = Pattern.compile("<option[^>]*value=\"(\\d{4}-\\d{2}-\\d{2})\"")
			.matcher(page);
		List<String> dates = new ArrayList<>();
		while (matcher.find()) {
			dates.add(matcher.group(1));
		}
		return dates;
	}

}
