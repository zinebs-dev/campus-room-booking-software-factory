package edu.campus.booking.booking;

import edu.campus.booking.FixedClockTestConfiguration;
import edu.campus.booking.room.Room;
import edu.campus.booking.room.RoomRepository;
import edu.campus.booking.user.User;
import edu.campus.booking.user.UserRepository;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Import(FixedClockTestConfiguration.class)
class DayViewHttpTest {

	private static final LocalDate TODAY = LocalDate.of(2026, 1, 16);

	private static final ZoneId CAMPUS_ZONE = ZoneId.of("Africa/Casablanca");

	@Autowired
	MockMvc mockMvc;

	@Autowired
	BookingRepository bookingRepository;

	@Autowired
	RoomRepository roomRepository;

	@Autowired
	UserRepository userRepository;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Value("${booking.horizon-days}")
	int horizonDays;

	@BeforeEach
	void removeBookingsBefore() {
		bookingRepository.deleteAll();
	}

	@AfterEach
	void removeBookingsAfter() {
		bookingRepository.deleteAll();
	}

	@Test
	void dayViewDefaultsToTodayOnCampusClockAndOffersConfiguredRange() throws Exception {
		MvcResult response = mockMvc.perform(get("/")).andReturn();

		assertEquals(200, response.getResponse().getStatus());
		String page = page(response);
		assertTrue(page.contains("Day view for 2026-01-16"),
			() -> "Default date should be today on the Campus clock (2026-01-16), page: " + page);

		LocalDate lastDate = TODAY.plusDays(horizonDays);
		List<String> expectedDates = TODAY.datesUntil(lastDate.plusDays(1))
			.map(LocalDate::toString)
			.toList();
		assertEquals(expectedDates, pickerDates(page));
	}

	@Test
	void dayViewShowsChosenDate() throws Exception {
		MvcResult response = mockMvc.perform(get("/").param("date", "2026-01-20")).andReturn();

		assertEquals(200, response.getResponse().getStatus());
		assertTrue(page(response).contains("Day view for 2026-01-20"));
	}

	@Test
	void dateOutsideAllowedRangeIsRefusedWithAllowedRangeNamed() throws Exception {
		LocalDate lastDate = TODAY.plusDays(horizonDays);

		assertRefused(TODAY.minusDays(1), lastDate);
		assertRefused(lastDate.plusDays(1), lastDate);
	}

	@Test
	void insertedBookingAppearsAsOccupiedInCampusTimeWithoutHolderIdentity() throws Exception {
		User holder = userRepository.findById(4L).orElseThrow();
		Room room = roomNamed("Salle A1");
		bookingRepository.save(new Booking(holder, room,
			campusInstant(TODAY, 10, 0), campusInstant(TODAY, 11, 0)));

		MvcResult response = mockMvc.perform(get("/").param("date", TODAY.toString())).andReturn();

		assertEquals(200, response.getResponse().getStatus());
		String page = page(response);
		String row = rowFor(page, "Salle A1");
		assertEquals("10:00-11:00", cellText(row, "occupied"));
		assertEquals("00:00-10:00, 11:00-24:00", cellText(row, "available"));
		assertEquals(1, countOccurrences(page, holder.getName()),
			() -> "Holder name should appear only in the User switcher: " + page);
		assertEquals(1, countOccurrences(page, "value=\"" + holder.getId() + "\""),
			() -> "Holder id should appear only in the User switcher: " + page);
		assertFalse(row.contains(holder.getName()));
		assertFalse(row.toLowerCase().contains("staff"));

		String otherPage = pageOf(get("/").param("date", TODAY.plusDays(1).toString()));
		String otherRow = rowFor(otherPage, "Salle A1");
		assertEquals("", cellText(otherRow, "occupied"));
		assertEquals("00:00-24:00", cellText(otherRow, "available"));
	}

	@Test
	void bookingInProgressOnTodayStaysOccupiedUntilItsEnd() throws Exception {
		User holder = userRepository.findById(1L).orElseThrow();
		Room room = roomNamed("Salle A1");
		bookingRepository.save(new Booking(holder, room,
			Instant.parse("2026-01-15T23:00:00Z"), Instant.parse("2026-01-16T00:00:00Z")));

		MvcResult response = mockMvc.perform(get("/")).andReturn();

		assertEquals(200, response.getResponse().getStatus());
		String page = page(response);
		assertTrue(page.contains("Day view for 2026-01-16"));
		String row = rowFor(page, "Salle A1");
		assertEquals("00:00-01:00", cellText(row, "occupied"));
		assertEquals("01:00-24:00", cellText(row, "available"));
	}

	@Test
	void cancelledBookingDoesNotOccupyTheDayView() throws Exception {
		User holder = userRepository.findById(1L).orElseThrow();
		Room room = roomNamed("Salle A1");
		Booking booking = bookingRepository.save(new Booking(holder, room,
			campusInstant(TODAY, 10, 0), campusInstant(TODAY, 11, 0)));
		jdbcTemplate.update("UPDATE booking SET cancelled = TRUE WHERE id = ?", booking.getId());

		MvcResult response = mockMvc.perform(get("/").param("date", TODAY.toString())).andReturn();

		assertEquals(200, response.getResponse().getStatus());
		String row = rowFor(page(response), "Salle A1");
		assertEquals("", cellText(row, "occupied"));
		assertEquals("00:00-24:00", cellText(row, "available"));
	}

	private long countOccurrences(String text, String needle) {
		long count = 0;
		int index = 0;
		while ((index = text.indexOf(needle, index)) >= 0) {
			count++;
			index += needle.length();
		}
		return count;
	}

	private Room roomNamed(String name) {
		return roomRepository.findAllByOrderByIdAsc()
			.stream()
			.filter(room -> room.getName().equals(name))
			.findFirst()
			.orElseThrow();
	}

	private Instant campusInstant(LocalDate date, int hour, int minute) {
		return ZonedDateTime.of(date, LocalTime.of(hour, minute), CAMPUS_ZONE).toInstant();
	}

	private void assertRefused(LocalDate requested, LocalDate lastDate) throws Exception {
		MvcResult response = mockMvc.perform(get("/").param("date", requested.toString())).andReturn();

		assertEquals(400, response.getResponse().getStatus());
		String body = page(response);
		assertTrue(body.contains("Allowed range"), () -> "Refusal should name the allowed range: " + body);
		assertTrue(body.contains(TODAY.toString()), () -> "Refusal should name today: " + body);
		assertTrue(body.contains(lastDate.toString()), () -> "Refusal should name the last date: " + body);
	}

	private String pageOf(org.springframework.test.web.servlet.RequestBuilder request) throws Exception {
		MvcResult response = mockMvc.perform(request).andReturn();
		assertEquals(200, response.getResponse().getStatus());
		return page(response);
	}

	private String page(MvcResult response) throws Exception {
		return response.getResponse().getContentAsString(StandardCharsets.UTF_8);
	}

	private String rowFor(String page, String roomName) {
		Matcher matcher = Pattern
			.compile("(?s)<tr[^>]*data-room=\"" + Pattern.quote(roomName) + "\"[^>]*>(.*?)</tr>")
			.matcher(page);
		assertTrue(matcher.find(), () -> "Missing row for " + roomName);
		return matcher.group(1);
	}

	private String cellText(String row, String cssClass) {
		Matcher matcher = Pattern
			.compile("(?s)<td[^>]*class=\"" + Pattern.quote(cssClass) + "\"[^>]*>(.*?)</td>")
			.matcher(row);
		assertTrue(matcher.find(), () -> "Missing " + cssClass + " cell in row: " + row);
		return matcher.group(1).replaceAll("<[^>]+>", "").trim();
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
