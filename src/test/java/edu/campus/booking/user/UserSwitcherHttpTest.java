package edu.campus.booking.user;

import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class UserSwitcherHttpTest {

	@Autowired
	MockMvc mockMvc;

	@Test
	void defaultCurrentUserIsFirstStudentAndSwitcherListsSeededUsersInSeedOrder() throws Exception {
		MvcResult response = mockMvc.perform(get("/")).andReturn();

		assertEquals(200, response.getResponse().getStatus());
		String page = response.getResponse().getContentAsString(StandardCharsets.UTF_8);
		assertCurrentUser(page, "Amine Benali", "Student");
		assertTrue(page.contains("Salma Idrissi"), () -> "Missing seeded Student Salma Idrissi");
		assertTrue(page.contains("Youssef Amrani"), () -> "Missing seeded Student Youssef Amrani");
		assertTrue(page.contains("Nadia Tazi"), () -> "Missing seeded Staff member Nadia Tazi");
		assertTrue(page.indexOf("Salma Idrissi") < page.indexOf("Youssef Amrani"),
			() -> "Salma Idrissi should come before Youssef Amrani in seed order");
		assertTrue(page.indexOf("Youssef Amrani") < page.indexOf("Nadia Tazi"),
			() -> "Youssef Amrani should come before Nadia Tazi in seed order");
	}

	@Test
	void switchingToStaffAndBackChangesCurrentUserOnlyForThatSession() throws Exception {
		MockHttpSession session = new MockHttpSession();

		mockMvc.perform(post("/user/switch").param("userId", "4").session(session))
			.andExpect(status().is3xxRedirection());

		String staffPage = pageOf(get("/").session(session));
		assertCurrentUser(staffPage, "Nadia Tazi", "Staff");

		String otherSessionPage = pageOf(get("/"));
		assertCurrentUser(otherSessionPage, "Amine Benali", "Student");

		mockMvc.perform(post("/user/switch").param("userId", "1").session(session))
			.andExpect(status().is3xxRedirection());

		String studentPage = pageOf(get("/").session(session));
		assertCurrentUser(studentPage, "Amine Benali", "Student");
	}

	@Test
	void switchingToUnknownUserIsRefusedAndLeavesCurrentUserUnchanged() throws Exception {
		MockHttpSession session = new MockHttpSession();
		mockMvc.perform(post("/user/switch").param("userId", "4").session(session))
			.andExpect(status().is3xxRedirection());

		mockMvc.perform(post("/user/switch").param("userId", "9999").session(session))
			.andExpect(status().is4xxClientError());

		String page = pageOf(get("/").session(session));
		assertCurrentUser(page, "Nadia Tazi", "Staff");
	}

	private String pageOf(org.springframework.test.web.servlet.RequestBuilder request) throws Exception {
		MvcResult response = mockMvc.perform(request).andReturn();
		assertEquals(200, response.getResponse().getStatus());
		return response.getResponse().getContentAsString(StandardCharsets.UTF_8);
	}

	private void assertCurrentUser(String page, String name, String role) {
		String text = page.replaceAll("<[^>]+>", " ").replaceAll("\\s+", " ");
		Pattern expected = Pattern.compile("Current User: " + Pattern.quote(name)
			+ " \\( " + Pattern.quote(role) + " \\)");
		assertTrue(expected.matcher(text).find(),
			() -> "Expected Current User " + name + " (" + role + ") in page: " + text);
	}

}
