package edu.campus.booking.user;

import jakarta.servlet.http.HttpSession;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class UserSwitcherAdvice {

	private final CurrentUserProvider currentUserProvider;
	private final UserRoster roster;

	public UserSwitcherAdvice(CurrentUserProvider currentUserProvider, UserRoster roster) {
		this.currentUserProvider = currentUserProvider;
		this.roster = roster;
	}

	@ModelAttribute
	public void exposeCurrentUser(Model model, HttpSession session) {
		model.addAttribute("currentUser", currentUserProvider.currentUser(session));
		model.addAttribute("users", roster.users());
	}

}
