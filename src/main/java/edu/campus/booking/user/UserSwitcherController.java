package edu.campus.booking.user;

import jakarta.servlet.http.HttpSession;
import java.net.URI;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserSwitcherController {

	private final UserRoster roster;
	private final CurrentUserProvider currentUserProvider;

	public UserSwitcherController(UserRoster roster, CurrentUserProvider currentUserProvider) {
		this.roster = roster;
		this.currentUserProvider = currentUserProvider;
	}

	@PostMapping("/user/switch")
	public ResponseEntity<Void> switchUser(@RequestParam long userId, HttpSession session) {
		Optional<User> chosen = roster.findById(userId);
		if (chosen.isEmpty()) {
			return ResponseEntity.badRequest().build();
		}
		currentUserProvider.switchTo(session, chosen.get());
		return ResponseEntity.status(HttpStatus.SEE_OTHER).location(URI.create("/")).build();
	}

}
