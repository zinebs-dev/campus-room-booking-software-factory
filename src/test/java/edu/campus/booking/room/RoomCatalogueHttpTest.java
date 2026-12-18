package edu.campus.booking.room;

import edu.campus.booking.PostgresImage;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers
class RoomCatalogueHttpTest {

	@Container
	static final PostgreSQLContainer POSTGRES = new PostgreSQLContainer(PostgresImage.fromCompose())
		.withDatabaseName("campus_booking")
		.withUsername("campus_booking")
		.withPassword("campus_booking");

	@DynamicPropertySource
	static void datasource(DynamicPropertyRegistry registry) {
		registry.add("spring.datasource.url", POSTGRES::getJdbcUrl);
		registry.add("spring.datasource.username", POSTGRES::getUsername);
		registry.add("spring.datasource.password", POSTGRES::getPassword);
	}

	@Value("${local.server.port}")
	int port;

	@Test
	void homePageListsSeededRoomCatalogue() throws Exception {
		HttpResponse<String> response = get("/");

		assertEquals(200, response.statusCode());
		String page = response.body();
		assertRoom(page, "Salle A1", "Bloc A", "30", "projecteur, tableau blanc, Wi-Fi");
		assertRoom(page, "Salle A2", "Bloc A", "40", "projecteur, tableau blanc, climatisation");
		assertRoom(page, "Salle B1", "Bloc B", "20", "tableau blanc, prises électriques, Wi-Fi");
		assertRoom(page, "Salle de travail 1", "Bibliothèque", "8", "tableau blanc, prises électriques");
		assertRoom(page, "Amphi 1", "Bloc principal", "150", "projecteur, système audio, climatisation");
		assertRoom(page, "Labo informatique 1", "Bloc C", "25", "postes informatiques, projecteur, climatisation");
		assertRoom(page, "Salle de réunion", "Administration", "12", "écran interactif, visioconférence, Wi-Fi");
		assertRoom(page, "Salle des professeurs", "Administration", "15", "projecteur, Wi-Fi, climatisation");
	}

	@Test
	void restrictedRoomsAreMarkedStaffOnly() throws Exception {
		HttpResponse<String> response = get("/");

		assertEquals(200, response.statusCode());
		Matcher matcher = Pattern.compile("(?i)staff only").matcher(response.body());
		int marks = 0;
		while (matcher.find()) {
			marks++;
		}
		assertEquals(3, marks);
	}

	private void assertRoom(String page, String name, String building, String capacity, String equipment) {
		assertTrue(page.contains(name), () -> "Missing Room name: " + name);
		assertTrue(page.contains(building), () -> "Missing building for " + name + ": " + building);
		assertTrue(page.contains(capacity), () -> "Missing Capacity for " + name + ": " + capacity);
		assertTrue(page.contains(equipment), () -> "Missing Equipment for " + name + ": " + equipment);
	}

	private HttpResponse<String> get(String path) throws Exception {
		HttpRequest request = HttpRequest.newBuilder(URI.create("http://localhost:" + port + path)).GET().build();
		return HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
	}

}
