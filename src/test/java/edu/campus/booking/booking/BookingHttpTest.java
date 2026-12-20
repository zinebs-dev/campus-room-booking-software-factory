package edu.campus.booking.booking;

import edu.campus.booking.FixedClockTestConfiguration;
import edu.campus.booking.room.Room;
import edu.campus.booking.room.RoomRepository;
import edu.campus.booking.user.User;
import edu.campus.booking.user.UserRepository;
import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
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
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.RequestBuilder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Import(FixedClockTestConfiguration.class)
class BookingHttpTest {

	private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm");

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

	@Autowired
	Clock clock;

	@Autowired
	ZoneId campusTimezone;

	@Value("${booking.min-duration-minutes}")
	int minDurationMinutes;

	@Value("${booking.horizon-days}")
	int horizonDays;

	private LocalDate today;

	@BeforeEach
	void removeBookingsBeforeAndFindToday() {
		bookingRepository.deleteAll();
		today = LocalDate.now(clock.withZone(campusTimezone));
	}

	@AfterEach
	void removeBookingsAfter() {
		bookingRepository.deleteAll();
	}

	@Test
	void dayViewHasBookingFormWithRoomDateStartAndEnd() throws Exception {
		String page = pageOf(get("/"));

		assertTrue(page.contains("action=\"/bookings\""), () -> "Booking form should post to /bookings: " + page);
		assertTrue(page.contains("name=\"room\""), () -> "Booking form should carry a Room field: " + page);
		assertTrue(page.contains("name=\"date\""), () -> "Booking form should carry a date field: " + page);
		assertTrue(page.contains("name=\"start\""), () -> "Booking form should carry a start field: " + page);
		assertTrue(page.contains("name=\"end\""), () -> "Booking form should carry an end field: " + page);
		assertEquals(today.toString(), inputValue(page, "date"));
		assertFalse(page.contains("name=\"duration\""), () -> "Duration must not be an input: " + page);
	}

	@Test
	void validRequestStoresBookingForCurrentUserAndShowsSlotOccupied() throws Exception {
		LocalDate date = today.plusDays(1);
		LocalTime start = LocalTime.of(10, 0);
		LocalTime end = start.plusMinutes(minDurationMinutes);
		Room room = roomNamed("Salle A1");
		MockHttpSession session = sessionAs(2L);

		MvcResult response = mockMvc.perform(post("/bookings").session(session)
			.param("room", room.getName())
			.param("date", date.toString())
			.param("start", TIME_FORMAT.format(start))
			.param("end", TIME_FORMAT.format(end)))
			.andReturn();

		assertEquals(200, response.getResponse().getStatus());
		String page = responsePage(response);
		String confirmation = elementText(page, "booking-confirmation");
		assertTrue(confirmation.contains(room.getName()), () -> "Confirmation should name the Room: " + confirmation);
		assertTrue(confirmation.contains(date.toString()), () -> "Confirmation should name the date: " + confirmation);
		assertTrue(confirmation.contains(TIME_FORMAT.format(start)),
			() -> "Confirmation should name the start in Campus time: " + confirmation);
		assertTrue(confirmation.contains(TIME_FORMAT.format(end)),
			() -> "Confirmation should name the end in Campus time: " + confirmation);

		List<Booking> stored = bookingRepository.findAll();
		assertEquals(1, stored.size());
		Booking booking = stored.get(0);
		Map<String, Object> storedRow = jdbcTemplate.queryForMap(
			"select user_id, room_id from booking where id = ?", booking.getId());
		User expectedBooker = userRepository.findById(2L).orElseThrow();
		assertEquals(expectedBooker.getId(), ((Number) storedRow.get("user_id")).longValue());
		assertEquals(room.getId(), ((Number) storedRow.get("room_id")).longValue());
		assertEquals(campusInstant(date, start), booking.getStart());
		assertEquals(campusInstant(date, end), booking.getEnd());
		assertFalse(booking.isCancelled());

		String dayView = pageOf(get("/").param("date", date.toString()));
		String row = rowFor(dayView, room.getName());
		assertEquals(TIME_FORMAT.format(start) + "-" + TIME_FORMAT.format(end), cellText(row, "occupied"));
	}

	@Test
	void offGridRequestIsRefusedKeepingDateAndTimesAndStoresNothing() throws Exception {
		LocalDate date = today.plusDays(1);
		Room room = roomNamed("Salle A1");

		MvcResult response = mockMvc.perform(post("/bookings")
			.param("room", room.getName())
			.param("date", date.toString())
			.param("start", "10:15")
			.param("end", "11:15"))
			.andReturn();

		assertEquals(400, response.getResponse().getStatus());
		String page = responsePage(response);
		assertTrue(page.contains("Day view for " + date), () -> "Refusal should re-render the day view: " + page);
		assertEquals(date.toString(), inputValue(page, "date"));
		assertEquals("10:15", inputValue(page, "start"));
		assertEquals("11:15", inputValue(page, "end"));
		String error = elementText(page, "field-validation");
		assertTrue(error.contains("30-minute"), () -> "Refusal should name the 30-minute grid: " + error);
		assertEquals(0, bookingRepository.count());
	}

	@Test
	void pastStartIsRefusedKeepingDateAndTimesAndStoresNothing() throws Exception {
		LocalDate date = today;
		LocalTime start = LocalTime.MIDNIGHT;
		LocalTime end = start.plusMinutes(minDurationMinutes);
		Room room = roomNamed("Salle A1");

		MvcResult response = mockMvc.perform(post("/bookings")
			.param("room", room.getName())
			.param("date", date.toString())
			.param("start", TIME_FORMAT.format(start))
			.param("end", TIME_FORMAT.format(end)))
			.andReturn();

		assertEquals(400, response.getResponse().getStatus());
		String page = responsePage(response);
		assertEquals(date.toString(), inputValue(page, "date"));
		assertEquals(TIME_FORMAT.format(start), inputValue(page, "start"));
		assertEquals(TIME_FORMAT.format(end), inputValue(page, "end"));
		String error = elementText(page, "field-validation");
		assertTrue(error.toLowerCase().contains("future"),
			() -> "Refusal should say the start must be strictly in the future: " + error);
		assertEquals(0, bookingRepository.count());
	}

	@Test
	void dateBeyondHorizonIsRefusedKeepingDateAndTimesAndStoresNothing() throws Exception {
		LocalDate date = today.plusDays(horizonDays + 1L);
		LocalTime start = LocalTime.of(10, 0);
		LocalTime end = start.plusMinutes(minDurationMinutes);
		Room room = roomNamed("Salle A1");

		MvcResult response = mockMvc.perform(post("/bookings")
			.param("room", room.getName())
			.param("date", date.toString())
			.param("start", TIME_FORMAT.format(start))
			.param("end", TIME_FORMAT.format(end)))
			.andReturn();

		assertEquals(400, response.getResponse().getStatus());
		String page = responsePage(response);
		assertTrue(page.contains("Day view for " + date), () -> "Refusal should re-render the day view: " + page);
		assertEquals(date.toString(), inputValue(page, "date"));
		assertEquals(TIME_FORMAT.format(start), inputValue(page, "start"));
		assertEquals(TIME_FORMAT.format(end), inputValue(page, "end"));
		String error = elementText(page, "field-validation");
		assertTrue(error.contains("Booking horizon"), () -> "Refusal should name the Booking horizon: " + error);
		assertEquals(0, bookingRepository.count());
	}

	private MockHttpSession sessionAs(long userId) throws Exception {
		MockHttpSession session = new MockHttpSession();
		mockMvc.perform(post("/user/switch").param("userId", Long.toString(userId)).session(session))
			.andExpect(status().is3xxRedirection());
		return session;
	}

	private Room roomNamed(String name) {
		return roomRepository.findAllByOrderByIdAsc()
			.stream()
			.filter(room -> room.getName().equals(name))
			.findFirst()
			.orElseThrow();
	}

	private Instant campusInstant(LocalDate date, LocalTime time) {
		return ZonedDateTime.of(date, time, campusTimezone).toInstant();
	}

	private String pageOf(RequestBuilder request) throws Exception {
		MvcResult response = mockMvc.perform(request).andReturn();
		assertEquals(200, response.getResponse().getStatus());
		return responsePage(response);
	}

	private String responsePage(MvcResult response) throws Exception {
		return response.getResponse().getContentAsString(StandardCharsets.UTF_8);
	}

	private String inputValue(String page, String fieldName) {
		Matcher element = Pattern
			.compile("<input[^>]*name=\"" + Pattern.quote(fieldName) + "\"[^>]*>")
			.matcher(page);
		assertTrue(element.find(), () -> "Missing input " + fieldName + " in page: " + page);
		Matcher value = Pattern.compile("value=\"([^\"]*)\"").matcher(element.group());
		return value.find() ? value.group(1) : "";
	}

	private String elementText(String page, String cssClass) {
		Matcher matcher = Pattern
			.compile("(?s)<[^>]+class=\"" + Pattern.quote(cssClass) + "\"[^>]*>(.*?)</[^>]+>")
			.matcher(page);
		assertTrue(matcher.find(), () -> "Missing element with class " + cssClass + " in page: " + page);
		return matcher.group(1).replaceAll("<[^>]+>", "").trim();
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

}
