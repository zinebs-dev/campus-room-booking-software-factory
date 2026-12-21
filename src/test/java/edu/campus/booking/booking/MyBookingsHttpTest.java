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
class MyBookingsHttpTest {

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

	@BeforeEach
	void removeBookingsBefore() {
		bookingRepository.deleteAll();
	}

	@AfterEach
	void removeBookingsAfter() {
		bookingRepository.deleteAll();
	}

	@Test
	void dayViewLinksToMyBookings() throws Exception {
		String page = pageOf(get("/"));

		assertTrue(page.contains("href=\"/bookings\""), () -> "Day view should link to My Bookings: " + page);
		assertTrue(page.contains("My Bookings"), () -> "Day view should name the My Bookings link: " + page);
	}

	@Test
	void myBookingsShowsOnlyCurrentUsersBookingsSplitIntoUpcomingAndPast() throws Exception {
		Booking upcoming = createBooking(1L, "Salle A1", TODAY, LocalTime.of(10, 0), LocalTime.of(11, 0));
		Booking ended = createBooking(1L, "Salle A1", TODAY.minusDays(1), LocalTime.of(10, 0),
			LocalTime.of(11, 0));
		Booking cancelled = createBooking(1L, "Salle A2", TODAY, LocalTime.of(12, 0), LocalTime.of(13, 0));
		cancelled.cancel();
		bookingRepository.save(cancelled);
		Booking anotherUsers = createBooking(2L, "Salle B1", TODAY, LocalTime.of(14, 0), LocalTime.of(15, 0));

		String page = pageOf(get("/bookings").session(sessionAs(1L)));

		assertTrue(page.contains("My Bookings"), () -> "Page should be My Bookings: " + page);
		assertTrue(page.contains("action=\"/user/switch\""), () -> "My Bookings should carry the User switcher: " + page);

		String upcomingTable = table(page, "upcoming-bookings");
		assertTrue(upcomingTable.contains("Salle A1"), () -> "Upcoming should show my Booking: " + upcomingTable);
		assertTrue(upcomingTable.contains(TODAY.toString()),
			() -> "Upcoming should show the Booking date: " + upcomingTable);
		assertTrue(upcomingTable.contains("10:00-11:00"),
			() -> "Upcoming should show the Booking interval: " + upcomingTable);
		assertTrue(upcomingTable.contains("Bloc A"), () -> "Upcoming should show the Room building: " + upcomingTable);
		assertTrue(upcomingTable.contains("<td>30</td>"),
			() -> "Upcoming should show the Room Capacity: " + upcomingTable);
		assertTrue(upcomingTable.contains("projecteur"),
			() -> "Upcoming should show the Room Equipment: " + upcomingTable);
		assertTrue(upcomingTable.contains("action=\"/bookings/" + upcoming.getId() + "/cancel\""),
			() -> "Upcoming Booking should offer the cancel action: " + upcomingTable);
		assertFalse(upcomingTable.contains("action=\"/bookings/" + ended.getId() + "/cancel\""),
			() -> "Ended Booking must not offer the cancel action: " + upcomingTable);
		assertFalse(upcomingTable.contains("action=\"/bookings/" + cancelled.getId() + "/cancel\""),
			() -> "Cancelled booking must not offer the cancel action: " + upcomingTable);
		assertFalse(upcomingTable.contains("action=\"/bookings/" + anotherUsers.getId() + "/cancel\""),
			() -> "Another User's Booking must not offer the cancel action: " + upcomingTable);

		String pastTable = table(page, "past-bookings");
		assertTrue(pastTable.contains("Ended booking"), () -> "Past should mark an Ended booking: " + pastTable);
		assertTrue(pastTable.contains("class=\"ended-booking\""),
			() -> "Ended booking should carry its own marking: " + pastTable);
		assertTrue(pastTable.contains("Cancelled booking"),
			() -> "Past should mark a Cancelled booking: " + pastTable);
		assertTrue(pastTable.contains("class=\"cancelled-booking\""),
			() -> "Cancelled booking should carry its own marking: " + pastTable);
		assertTrue(pastTable.contains("Salle A2"), () -> "Past should keep the Cancelled booking visible: " + pastTable);
		assertTrue(pastTable.contains("12:00-13:00"),
			() -> "Past should keep the Cancelled booking interval: " + pastTable);
		assertFalse(pastTable.contains("action=\"/bookings/" + ended.getId() + "/cancel\""),
			() -> "Ended Booking must not offer the cancel action: " + pastTable);
		assertFalse(pastTable.contains("action=\"/bookings/" + cancelled.getId() + "/cancel\""),
			() -> "Cancelled booking must not offer the cancel action: " + pastTable);

		assertFalse(page.contains("Salle B1"), () -> "Another User's Booking must not be listed: " + page);
		assertFalse(page.contains("14:00-15:00"), () -> "Another User's interval must not be listed: " + page);
	}

	@Test
	void cancellingOwnBookingKeepsTheRowMarksItCancelledAndReleasesTheInterval() throws Exception {
		LocalDate date = TODAY.plusDays(1);
		createBooking(2L, "Salle A1", date, LocalTime.of(9, 0), LocalTime.of(10, 0));
		Booking booking = createBooking(1L, "Salle A1", date, LocalTime.of(10, 0), LocalTime.of(11, 0));
		Long bookingId = booking.getId();
		Instant originalStart = booking.getStart();
		Instant originalEnd = booking.getEnd();

		MvcResult response = mockMvc.perform(post("/bookings/" + bookingId + "/cancel").session(sessionAs(1L)))
			.andReturn();

		assertTrue(response.getResponse().getStatus() >= 300 && response.getResponse().getStatus() < 400,
			() -> "Cancelling should redirect to My Bookings, status: " + response.getResponse().getStatus());
		assertEquals("/bookings", response.getResponse().getRedirectedUrl());

		Booking stored = bookingRepository.findById(bookingId).orElseThrow();
		assertTrue(stored.isCancelled(), () -> "Cancelling should set the cancelled marker");
		assertEquals(originalStart, stored.getStart(), () -> "Cancelling must not change the interval");
		assertEquals(originalEnd, stored.getEnd(), () -> "Cancelling must not change the interval");
		assertEquals(2, bookingRepository.count(), () -> "Cancelling must not delete the row");

		String dayView = pageOf(get("/").param("date", date.toString()).session(sessionAs(3L)));
		String row = rowFor(dayView, "Salle A1");
		assertEquals("09:00-10:00", cellText(row, "occupied"), () -> "A Cancelled booking must not occupy its Room");
		assertEquals("00:00-09:00, 10:00-24:00", cellText(row, "available"),
			() -> "The released interval should show as Available");

		MvcResult rebooked = mockMvc.perform(post("/bookings").session(sessionAs(3L))
			.param("room", "Salle A1")
			.param("date", date.toString())
			.param("start", "10:00")
			.param("end", "11:00"))
			.andReturn();

		assertEquals(200, rebooked.getResponse().getStatus());
		String rebookedPage = responsePage(rebooked);
		assertTrue(rebookedPage.contains("booking-confirmation"),
			() -> "Another User should be able to book the released interval: " + rebookedPage);
		assertEquals(3, bookingRepository.count());
		assertEquals(1, bookingRepository.findAll().stream().filter(Booking::isCancelled).count(),
			() -> "The new Booking should be un-cancelled");
	}

	@Test
	void bookerCanCancelAfterTheBookingHasStarted() throws Exception {
		Booking booking = createBooking(1L, "Salle A1", TODAY, LocalTime.of(0, 0), LocalTime.of(1, 0));

		MvcResult response = mockMvc.perform(post("/bookings/" + booking.getId() + "/cancel").session(sessionAs(1L)))
			.andReturn();

		assertTrue(response.getResponse().getStatus() >= 300 && response.getResponse().getStatus() < 400,
			() -> "An in-progress Booking should be cancellable, status: " + response.getResponse().getStatus());
		assertTrue(bookingRepository.findById(booking.getId()).orElseThrow().isCancelled());
	}

	@Test
	void endedBookingCannotBeCancelled() throws Exception {
		Booking ended = createBooking(1L, "Salle A1", TODAY.minusDays(1), LocalTime.of(10, 0),
			LocalTime.of(11, 0));

		MvcResult response = mockMvc.perform(post("/bookings/" + ended.getId() + "/cancel").session(sessionAs(1L)))
			.andReturn();

		assertEquals(400, response.getResponse().getStatus());
		String page = responsePage(response);
		assertTrue(page.contains("My Bookings"), () -> "Refusal should re-render My Bookings: " + page);
		String refusal = elementText(page, "cancel-refusal");
		assertTrue(refusal.contains("Ended booking"), () -> "Refusal should name the Ended booking: " + refusal);
		assertFalse(bookingRepository.findById(ended.getId()).orElseThrow().isCancelled(),
			() -> "An Ended booking is final and must not be cancelled");
	}

	@Test
	void cancelledBookingCannotBeCancelledAgain() throws Exception {
		Booking cancelled = createBooking(1L, "Salle A1", TODAY.plusDays(1), LocalTime.of(10, 0),
			LocalTime.of(11, 0));
		cancelled.cancel();
		bookingRepository.save(cancelled);

		MvcResult response = mockMvc.perform(post("/bookings/" + cancelled.getId() + "/cancel").session(sessionAs(1L)))
			.andReturn();

		assertEquals(400, response.getResponse().getStatus());
		String refusal = elementText(responsePage(response), "cancel-refusal");
		assertTrue(refusal.contains("Cancelled booking"),
			() -> "Refusal should name the Cancelled booking: " + refusal);
		assertTrue(bookingRepository.findById(cancelled.getId()).orElseThrow().isCancelled(),
			() -> "A Cancelled booking stays cancelled");
	}

	@Test
	void anotherUsersBookingCannotBeCancelled() throws Exception {
		Booking anotherUsers = createBooking(2L, "Salle A1", TODAY.plusDays(1), LocalTime.of(10, 0),
			LocalTime.of(11, 0));

		MvcResult response = mockMvc.perform(
			post("/bookings/" + anotherUsers.getId() + "/cancel").session(sessionAs(1L)))
			.andReturn();

		assertEquals(400, response.getResponse().getStatus());
		String page = responsePage(response);
		String refusal = elementText(page, "cancel-refusal");
		assertTrue(refusal.toLowerCase().contains("booker"),
			() -> "Refusal should say only the booker may cancel: " + refusal);
		assertFalse(bookingRepository.findById(anotherUsers.getId()).orElseThrow().isCancelled(),
			() -> "Another User's Booking must stay un-cancelled");

		String myBookings = pageOf(get("/bookings").session(sessionAs(1L)));
		assertFalse(myBookings.contains("action=\"/bookings/" + anotherUsers.getId() + "/cancel\""),
			() -> "No cancel action should be offered for another User's Booking: " + myBookings);
	}

	@Test
	void staffMemberCannotCancelAnotherUsersBooking() throws Exception {
		Booking booking = createBooking(1L, "Salle A1", TODAY.plusDays(1), LocalTime.of(10, 0),
			LocalTime.of(11, 0));

		MvcResult response = mockMvc.perform(post("/bookings/" + booking.getId() + "/cancel").session(sessionAs(4L)))
			.andReturn();

		assertEquals(400, response.getResponse().getStatus());
		String refusal = elementText(responsePage(response), "cancel-refusal");
		assertTrue(refusal.toLowerCase().contains("booker"),
			() -> "Staff must not cancel another User's Booking: " + refusal);
		assertFalse(bookingRepository.findById(booking.getId()).orElseThrow().isCancelled(),
			() -> "Another User's Booking must stay un-cancelled");

		String staffMyBookings = pageOf(get("/bookings").session(sessionAs(4L)));
		assertFalse(staffMyBookings.contains("action=\"/bookings/" + booking.getId() + "/cancel\""),
			() -> "No cancel action should be offered to Staff for another User's Booking: " + staffMyBookings);
	}

	private Booking createBooking(long userId, String roomName, LocalDate date, LocalTime start, LocalTime end) {
		User user = userRepository.findById(userId).orElseThrow();
		Room room = roomNamed(roomName);
		return bookingRepository.save(new Booking(user, room, campusInstant(date, start), campusInstant(date, end)));
	}

	private Room roomNamed(String name) {
		return roomRepository.findAllByOrderByIdAsc()
			.stream()
			.filter(room -> room.getName().equals(name))
			.findFirst()
			.orElseThrow();
	}

	private Instant campusInstant(LocalDate date, LocalTime time) {
		return ZonedDateTime.of(date, time, CAMPUS_ZONE).toInstant();
	}

	private MockHttpSession sessionAs(long userId) throws Exception {
		MockHttpSession session = new MockHttpSession();
		mockMvc.perform(post("/user/switch").param("userId", Long.toString(userId)).session(session))
			.andExpect(status().is3xxRedirection());
		return session;
	}

	private String pageOf(RequestBuilder request) throws Exception {
		MvcResult response = mockMvc.perform(request).andReturn();
		assertEquals(200, response.getResponse().getStatus());
		return responsePage(response);
	}

	private String responsePage(MvcResult response) throws Exception {
		return response.getResponse().getContentAsString(StandardCharsets.UTF_8);
	}

	private String table(String page, String cssClass) {
		Matcher matcher = Pattern
			.compile("(?s)<table[^>]*class=\"" + Pattern.quote(cssClass) + "\"[^>]*>(.*?)</table>")
			.matcher(page);
		assertTrue(matcher.find(), () -> "Missing table with class " + cssClass + " in page: " + page);
		return matcher.group(1);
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
