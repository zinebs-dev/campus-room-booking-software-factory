package edu.campus.booking.user;

import jakarta.servlet.http.HttpSession;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class CurrentUserProvider {

	static final String SESSION_ATTRIBUTE = "currentUserId";

	private final UserRoster roster;

	public CurrentUserProvider(UserRoster roster) {
		this.roster = roster;
	}

	public User currentUser(HttpSession session) {
		Object chosenId = session.getAttribute(SESSION_ATTRIBUTE);
		if (chosenId instanceof Long userId) {
			Optional<User> chosen = roster.findById(userId);
			if (chosen.isPresent()) {
				return chosen.get();
			}
		}
		return roster.firstStudent();
	}

	public void switchTo(HttpSession session, User user) {
		session.setAttribute(SESSION_ATTRIBUTE, user.getId());
	}

}
