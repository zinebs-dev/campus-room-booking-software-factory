package edu.campus.booking.booking;

import edu.campus.booking.FixedClockTestConfiguration;
import edu.campus.booking.room.Room;
import edu.campus.booking.room.RoomRepository;
import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.ConnectionCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:double-booking-race;LOCK_TIMEOUT=10000")
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Import({ FixedClockTestConfiguration.class, BookingSaveGateTestConfiguration.class })
class DoubleBookingConcurrencyTest {

	@Autowired
	MockMvc mockMvc;

	@Autowired
	BookingRepository bookingRepository;

	@Autowired
	RoomRepository roomRepository;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	Clock clock;

	@Autowired
	ZoneId campusTimezone;

	private LocalDate today;

	@BeforeEach
	void removeBookingsBeforeAndResetGate() {
		bookingRepository.deleteAll();
		BookingSaveGateTestConfiguration.resetSaveGate();
		today = LocalDate.now(clock.withZone(campusTimezone));
	}

	@AfterEach
	void removeBookingsAfter() {
		bookingRepository.deleteAll();
	}

	@Test
	void twoRacingRequestsForOverlappingIntervalsOnSameRoomLeaveExactlyOneBooking() throws Exception {
		assertH2Preconditions();

		LocalDate date = today.plusDays(1);
		Room room = roomRepository.findByName("Salle A1").orElseThrow();
		MockHttpSession firstSession = sessionAs(1L);
		MockHttpSession secondSession = sessionAs(2L);
		CyclicBarrier startTogether = new CyclicBarrier(2);

		ExecutorService executor = Executors.newFixedThreadPool(2);
		try {
			Future<Outcome> first = executor.submit(() -> requestBooking(startTogether, firstSession, room, date,
				"10:00", "11:00"));
			Future<Outcome> second = executor.submit(() -> requestBooking(startTogether, secondSession, room, date,
				"10:30", "11:30"));

			List<Outcome> outcomes = List.of(first.get(15, TimeUnit.SECONDS), second.get(15, TimeUnit.SECONDS));

			assertEquals(1, bookingRepository.count(),
				() -> "Exactly one Booking must be stored, outcomes: " + outcomes);
			assertEquals(1, outcomes.stream().filter(outcome -> outcome.status() == 200).count(),
				() -> "Exactly one request must be accepted, outcomes: " + outcomes);
			assertEquals(1, outcomes.stream().filter(outcome -> outcome.status() == 400).count(),
				() -> "Exactly one request must be refused, outcomes: " + outcomes);
			Outcome refused = outcomes.stream()
				.filter(outcome -> outcome.status() == 400)
				.findFirst()
				.orElseThrow();
			assertTrue(refused.body().contains("Double booking"),
				() -> "Refusal should name the Double booking rule: " + refused.body());
		}
		finally {
			executor.shutdownNow();
		}
	}

	private void assertH2Preconditions() {
		String version = jdbcTemplate.execute(
			(ConnectionCallback<String>) connection -> connection.getMetaData().getDatabaseProductVersion());
		assertTrue(version != null && version.startsWith("2.5.252"),
			() -> "ADR-0026 is proven on H2 2.5.252, found: " + version);

		String isolation = jdbcTemplate.queryForObject(
			"SELECT ISOLATION_LEVEL FROM INFORMATION_SCHEMA.SESSIONS WHERE SESSION_ID = SESSION_ID()", String.class);
		assertEquals("READ COMMITTED", isolation,
			"ADR-0026 assumes READ_COMMITTED isolation");

		long lockTimeout = Long.parseLong(jdbcTemplate.queryForObject("SELECT LOCK_TIMEOUT()", String.class));
		assertTrue(lockTimeout > BookingSaveGateTestConfiguration.SAVE_GATE_TIMEOUT_MILLIS,
			() -> "H2 LOCK_TIMEOUT must exceed the test gate wait, found: " + lockTimeout);
	}

	private Outcome requestBooking(CyclicBarrier startTogether, MockHttpSession session, Room room, LocalDate date,
			String start, String end) throws Exception {
		startTogether.await(5, TimeUnit.SECONDS);
		MvcResult response = mockMvc.perform(post("/bookings").session(session)
			.param("room", room.getName())
			.param("date", date.toString())
			.param("start", start)
			.param("end", end))
			.andReturn();
		return new Outcome(response.getResponse().getStatus(),
			response.getResponse().getContentAsString(StandardCharsets.UTF_8));
	}

	private MockHttpSession sessionAs(long userId) throws Exception {
		MockHttpSession session = new MockHttpSession();
		mockMvc.perform(post("/user/switch").param("userId", Long.toString(userId)).session(session))
			.andExpect(status().is3xxRedirection());
		return session;
	}

	private record Outcome(int status, String body) {
	}

}
