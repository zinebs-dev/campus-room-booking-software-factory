package edu.campus.booking.room;

import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class RoomCatalogueHttpTest {

	@Autowired
	MockMvc mockMvc;

	@Test
	void homePageListsSeededRoomCatalogue() throws Exception {
		MvcResult response = mockMvc.perform(get("/")).andReturn();

		assertEquals(200, response.getResponse().getStatus());
		String page = response.getResponse().getContentAsString(StandardCharsets.UTF_8);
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
		MvcResult response = mockMvc.perform(get("/")).andReturn();

		assertEquals(200, response.getResponse().getStatus());
		Matcher matcher = Pattern.compile("(?i)staff only")
			.matcher(response.getResponse().getContentAsString(StandardCharsets.UTF_8));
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

}
