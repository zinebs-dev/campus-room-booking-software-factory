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
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Import(FixedClockTestConfiguration.class)
class DoubleBookingHttpTest {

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
	void overlappingRequestIsRefusedNamingOccupiedIntervalWithoutHolderAndKeepsForm() throws Exception {
		LocalDate date = today.plusDays(1);
		Room room = roomNamed("Salle A1");
		User holder = userRepository.findById(2L).orElseThrow();
		bookingRepository.save(new Booking(holder, room,
			campusInstant(date, LocalTime.of(10, 0)), campusInstant(date, LocalTime.of(11, 0))));

		MvcResult response = mockMvc.perform(post("/bookings").session(sessionAs(3L))
			.param("room", room.getName())
			.param("date", date.toString())
			.param("start", "10:30")
			.param("end", "11:30"))
			.andReturn();

		assertEquals(400, response.getResponse().getStatus());
		String page = responsePage(response);
		assertTrue(page.contains("Day view for " + date), () -> "Refusal should re-render the day view: " + page);
		assertEquals(date.toString(), inputValue(page, "date"));
		assertEquals("10:30", inputValue(page, "start"));
		assertEquals("11:30", inputValue(page, "end"));
		assertTrue(isOptionSelected(page, room.getName()),
			() -> "Refusal should keep the requested Room selected: " + page);

		String row = rowFor(page, room.getName());
		assertEquals("10:00-11:00", cellText(row, "occupied"));
		assertFalse(row.contains(holder.getName()),
			() -> "Occupied row must not identify the User who holds the Booking: " + row);
		assertEquals(1, countOccurrences(page, holder.getName()),
			() -> "Holder name should appear only in the User switcher: " + page);

		String refusal = elementText(page, "double-booking");
		assertTrue(refusal.contains("Double booking"),
			() -> "Refusal should name the Double booking rule: " + refusal);
		assertTrue(refusal.contains("10:00") && refusal.contains("11:00"),
			() -> "Refusal should name the occupying interval in Campus time: " + refusal);
		assertFalse(refusal.contains("09:00"),
			() -> "Refusal must print Campus time, not UTC: " + refusal);
		assertFalse(refusal.contains(holder.getName()), () -> "Refusal must not identify the holder: " + refusal);
		assertFalse(refusal.toLowerCase().contains("restricted"),
			() -> "Double booking refusal must be distinct from the Restricted room refusal: " + refusal);
		assertFalse(refusal.contains("30-minute") || refusal.contains("Duration limit")
				|| refusal.contains("Booking horizon") || refusal.toLowerCase().contains("future"),
			() -> "Double booking refusal must be distinct from field validation: " + refusal);
		assertFalse(page.contains("class=\"field-validation\""),
			() -> "A Double booking refusal is not field validation: " + page);

		assertEquals(1, bookingRepository.count());
	}

	@Test
	void touchingIntervalOnSameRoomIsAccepted() throws Exception {
		LocalDate date = today.plusDays(1);
		Room room = roomNamed("Salle A1");
		User holder = userRepository.findById(2L).orElseThrow();
		bookingRepository.save(new Booking(holder, room,
			campusInstant(date, LocalTime.of(10, 0)), campusInstant(date, LocalTime.of(11, 0))));

		MvcResult response = mockMvc.perform(post("/bookings").session(sessionAs(3L))
			.param("room", room.getName())
			.param("date", date.toString())
			.param("start", "11:00")
			.param("end", "12:00"))
			.andReturn();

		assertEquals(200, response.getResponse().getStatus());
		assertStoredBooking(date, room, LocalTime.of(11, 0), LocalTime.of(12, 0));
		assertEquals(2, bookingRepository.count());
	}

	@Test
	void cancelledBookingDoesNotBlockOverlappingRequest() throws Exception {
		LocalDate date = today.plusDays(1);
		Room room = roomNamed("Salle A1");
		User holder = userRepository.findById(2L).orElseThrow();
		Booking cancelled = bookingRepository.save(new Booking(holder, room,
			campusInstant(date, LocalTime.of(10, 0)), campusInstant(date, LocalTime.of(11, 0))));
		jdbcTemplate.update("UPDATE booking SET cancelled = TRUE WHERE id = ?", cancelled.getId());

		MvcResult response = mockMvc.perform(post("/bookings").session(sessionAs(3L))
			.param("room", room.getName())
			.param("date", date.toString())
			.param("start", "10:30")
			.param("end", "11:30"))
			.andReturn();

		assertEquals(200, response.getResponse().getStatus());
		assertStoredBooking(date, room, LocalTime.of(10, 30), LocalTime.of(11, 30));
		assertEquals(2, bookingRepository.count());
	}

	@Test
	void overlappingRequestInAnotherRoomIsAcceptedForSameUser() throws Exception {
		LocalDate date = today.plusDays(1);
		Room firstRoom = roomNamed("Salle A1");
		Room secondRoom = roomNamed("Salle A2");
		User holder = userRepository.findById(2L).orElseThrow();
		bookingRepository.save(new Booking(holder, firstRoom,
			campusInstant(date, LocalTime.of(10, 0)), campusInstant(date, LocalTime.of(11, 0))));

		MvcResult response = mockMvc.perform(post("/bookings").session(sessionAs(2L))
			.param("room", secondRoom.getName())
			.param("date", date.toString())
			.param("start", "10:30")
			.param("end", "11:30"))
			.andReturn();

		assertEquals(200, response.getResponse().getStatus());
		assertStoredBooking(date, secondRoom, LocalTime.of(10, 30), LocalTime.of(11, 30));
		assertEquals(2, bookingRepository.count());
	}

	@Test
	void doubleBookingRuleAppliesToStaffRoleToo() throws Exception {
		LocalDate date = today.plusDays(1);
		Room room = roomNamed("Salle A1");
		User holder = userRepository.findById(2L).orElseThrow();
		bookingRepository.save(new Booking(holder, room,
			campusInstant(date, LocalTime.of(10, 0)), campusInstant(date, LocalTime.of(11, 0))));

		MvcResult response = mockMvc.perform(post("/bookings").session(sessionAs(4L))
			.param("room", room.getName())
			.param("date", date.toString())
			.param("start", "10:30")
			.param("end", "11:30"))
			.andReturn();

		assertEquals(400, response.getResponse().getStatus());
		assertTrue(responsePage(response).contains("Double booking"));
		assertEquals(1, bookingRepository.count());
	}

	@Test
	void afterRefusalNewRequestForFreeIntervalStoresExactlyRequestedInterval() throws Exception {
		LocalDate date = today.plusDays(1);
		Room room = roomNamed("Salle A1");
		User holder = userRepository.findById(2L).orElseThrow();
		bookingRepository.save(new Booking(holder, room,
			campusInstant(date, LocalTime.of(10, 0)), campusInstant(date, LocalTime.of(11, 0))));

		MvcResult refused = mockMvc.perform(post("/bookings").session(sessionAs(3L))
			.param("room", room.getName())
			.param("date", date.toString())
			.param("start", "10:30")
			.param("end", "11:30"))
			.andReturn();
		assertEquals(400, refused.getResponse().getStatus());
		assertEquals(1, bookingRepository.count());

		MvcResult accepted = mockMvc.perform(post("/bookings").session(sessionAs(3L))
			.param("room", room.getName())
			.param("date", date.toString())
			.param("start", "12:00")
			.param("end", "13:00"))
			.andReturn();
		assertEquals(200, accepted.getResponse().getStatus());
		assertStoredBooking(date, room, LocalTime.of(12, 0), LocalTime.of(13, 0));
		assertEquals(2, bookingRepository.count());
	}

	@Test
	void studentBookingRestrictedRoomIsStillAcceptedAtThisStage() throws Exception {
		LocalDate date = today.plusDays(1);
		Room restrictedRoom = roomNamed("Labo informatique 1");

		MvcResult response = mockMvc.perform(post("/bookings").session(sessionAs(1L))
			.param("room", restrictedRoom.getName())
			.param("date", date.toString())
			.param("start", "10:00")
			.param("end", "11:00"))
			.andReturn();

		assertEquals(200, response.getResponse().getStatus());
		assertStoredBooking(date, restrictedRoom, LocalTime.of(10, 0), LocalTime.of(11, 0));
		assertEquals(1, bookingRepository.count());
	}

	private void assertStoredBooking(LocalDate date, Room room, LocalTime start, LocalTime end) {
		Instant expectedStart = campusInstant(date, start);
		Instant expectedEnd = campusInstant(date, end);
		assertTrue(bookingRepository.findAll().stream()
			.anyMatch(booking -> booking.getRoom().getId().equals(room.getId())
					&& booking.getStart().equals(expectedStart)
					&& booking.getEnd().equals(expectedEnd)
					&& !booking.isCancelled()),
			() -> "Expected a stored Booking for " + room.getName() + " from " + start + " to " + end);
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

	private boolean isOptionSelected(String page, String value) {
		Matcher option = Pattern
			.compile("<option[^>]*value=\"" + Pattern.quote(value) + "\"[^>]*>")
			.matcher(page);
		while (option.find()) {
			if (option.group().contains("selected")) {
				return true;
			}
		}
		return false;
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
