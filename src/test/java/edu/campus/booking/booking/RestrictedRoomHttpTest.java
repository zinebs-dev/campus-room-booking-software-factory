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
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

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
class RestrictedRoomHttpTest {

	@Autowired
	MockMvc mockMvc;

	@Autowired
	BookingRepository bookingRepository;

	@Autowired
	RoomRepository roomRepository;

	@Autowired
	UserRepository userRepository;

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
	void studentIsRefusedARestrictedRoomNamingTheRestrictionAndKeepingTheForm() throws Exception {
		LocalDate date = today.plusDays(1);
		Room room = roomNamed("Labo informatique 1");

		MvcResult response = mockMvc.perform(post("/bookings").session(sessionAs(1L))
			.param("room", room.getName())
			.param("date", date.toString())
			.param("start", "10:00")
			.param("end", "11:00"))
			.andReturn();

		assertEquals(400, response.getResponse().getStatus());
		String page = responsePage(response);
		assertTrue(page.contains("Day view for " + date), () -> "Refusal should re-render the day view: " + page);
		assertEquals(date.toString(), inputValue(page, "date"));
		assertEquals("10:00", inputValue(page, "start"));
		assertEquals("11:00", inputValue(page, "end"));
		assertTrue(isOptionSelected(page, room.getName()),
			() -> "Refusal should keep the requested Room selected: " + page);

		String refusal = elementText(page, "restricted-room");
		assertTrue(refusal.contains("Restricted room"),
			() -> "Refusal should name the restriction: " + refusal);
		assertTrue(refusal.contains("Staff"), () -> "Refusal should name the Staff Role: " + refusal);
		assertFalse(refusal.contains("Double booking"),
			() -> "Restricted room refusal must be distinct from the Double booking refusal: " + refusal);
		assertFalse(refusal.contains("30-minute") || refusal.contains("Duration limit")
				|| refusal.contains("Booking horizon") || refusal.toLowerCase().contains("future"),
			() -> "Restricted room refusal must be distinct from field validation: " + refusal);
		assertFalse(page.contains("class=\"field-validation\""),
			() -> "A Restricted room refusal is not field validation: " + page);
		assertFalse(page.contains("class=\"double-booking\""),
			() -> "A Restricted room refusal is not a Double booking refusal: " + page);

		assertEquals(0, bookingRepository.count());
	}

	@Test
	void staffMemberBooksTheSameRestrictedRoom() throws Exception {
		LocalDate date = today.plusDays(1);
		Room room = roomNamed("Labo informatique 1");

		MvcResult response = mockMvc.perform(post("/bookings").session(sessionAs(4L))
			.param("room", room.getName())
			.param("date", date.toString())
			.param("start", "10:00")
			.param("end", "11:00"))
			.andReturn();

		assertEquals(200, response.getResponse().getStatus());
		String page = responsePage(response);
		String confirmation = elementText(page, "booking-confirmation");
		assertTrue(confirmation.contains(room.getName()), () -> "Confirmation should name the Room: " + confirmation);
		assertEquals(1, bookingRepository.count());
		Booking stored = bookingRepository.findAll().get(0);
		assertEquals(4L, stored.getUser().getId());
		assertEquals(room.getId(), stored.getRoom().getId());
		assertEquals(campusInstant(date, LocalTime.of(10, 0)), stored.getStart());
		assertEquals(campusInstant(date, LocalTime.of(11, 0)), stored.getEnd());
	}

	@Test
	void studentBooksANonRestrictedRoom() throws Exception {
		LocalDate date = today.plusDays(1);
		Room room = roomNamed("Salle A1");

		MvcResult response = mockMvc.perform(post("/bookings").session(sessionAs(1L))
			.param("room", room.getName())
			.param("date", date.toString())
			.param("start", "10:00")
			.param("end", "11:00"))
			.andReturn();

		assertEquals(200, response.getResponse().getStatus());
		assertEquals(1, bookingRepository.count());
		Booking stored = bookingRepository.findAll().get(0);
		assertEquals(1L, stored.getUser().getId());
		assertEquals(room.getId(), stored.getRoom().getId());
	}

	@Test
	void studentOnOccupiedRestrictedRoomGetsTheRestrictedRefusalWithoutTheOccupyingInterval() throws Exception {
		LocalDate date = today.plusDays(1);
		Room room = roomNamed("Labo informatique 1");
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
		assertEquals(date.toString(), inputValue(page, "date"));
		assertEquals("10:30", inputValue(page, "start"));
		assertEquals("11:30", inputValue(page, "end"));

		String refusal = elementText(page, "restricted-room");
		assertTrue(refusal.contains("Restricted room"),
			() -> "Occupied Restricted room should still give the restricted-room refusal: " + refusal);
		assertFalse(refusal.contains("10:00") || refusal.contains("11:00"),
			() -> "Restricted room refusal must not name the occupying interval: " + refusal);
		assertFalse(page.contains("Double booking"),
			() -> "A Student must never reach the Double booking rule on a Restricted room: " + page);
		assertFalse(page.contains("class=\"double-booking\""),
			() -> "The response must not carry a Double booking refusal: " + page);
		assertFalse(page.contains("class=\"field-validation\""),
			() -> "The response must not carry a field validation refusal: " + page);
		assertEquals(1, bookingRepository.count(), () -> "The holder's Booking must be the only one stored");
	}

	@Test
	void fieldValidationRunsBeforeTheRestrictedRoomRule() throws Exception {
		LocalDate date = today.plusDays(1);
		Room room = roomNamed("Labo informatique 1");

		MvcResult response = mockMvc.perform(post("/bookings").session(sessionAs(1L))
			.param("room", room.getName())
			.param("date", date.toString())
			.param("start", "10:15")
			.param("end", "11:15"))
			.andReturn();

		assertEquals(400, response.getResponse().getStatus());
		String page = responsePage(response);
		String error = elementText(page, "field-validation");
		assertTrue(error.contains("30-minute"), () -> "Refusal should name the 30-minute grid: " + error);
		assertFalse(page.contains("class=\"restricted-room\""),
			() -> "Field validation must be reported before the Restricted room rule: " + page);
		assertEquals(0, bookingRepository.count());
	}

	@Test
	void studentIsRefusedInEveryRestrictedRoom() throws Exception {
		LocalDate date = today.plusDays(1);
		List<Room> restrictedRooms = roomRepository.findAllByOrderByIdAsc()
			.stream()
			.filter(Room::isRestricted)
			.toList();
		assertEquals(3, restrictedRooms.size(), () -> "The seeded Room catalogue has three Restricted rooms");

		for (Room room : restrictedRooms) {
			MvcResult response = mockMvc.perform(post("/bookings").session(sessionAs(1L))
				.param("room", room.getName())
				.param("date", date.toString())
				.param("start", "10:00")
				.param("end", "11:00"))
				.andReturn();

			assertEquals(400, response.getResponse().getStatus(),
				() -> "A Student must be refused in Restricted room " + room.getName());
			assertTrue(elementText(responsePage(response), "restricted-room").contains("Restricted room"),
				() -> "Refusal should name the restriction for " + room.getName());
		}

		assertEquals(0, bookingRepository.count());
	}

	@Test
	void restrictedRoomStaysVisibleAndMarkedStaffOnlyToStudentAndStaff() throws Exception {
		Room room = roomNamed("Labo informatique 1");

		for (long userId : new long[] { 1L, 4L }) {
			String page = pageOf(get("/").session(sessionAs(userId)));
			String row = rowFor(page, room.getName());
			assertTrue(row.contains(room.getName()), () -> "Restricted room should stay visible: " + row);
			assertTrue(row.contains("staff only"), () -> "Restricted room should be marked staff only: " + row);
		}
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

	private String pageOf(org.springframework.test.web.servlet.RequestBuilder request) throws Exception {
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

}
