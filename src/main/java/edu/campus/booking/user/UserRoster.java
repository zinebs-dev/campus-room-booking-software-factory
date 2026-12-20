package edu.campus.booking.user;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class UserRoster {

	private final UserRepository users;

	public UserRoster(UserRepository users) {
		this.users = users;
	}

	public List<User> users() {
		return users.findAllByOrderByIdAsc();
	}

	public Optional<User> findById(long id) {
		return users.findById(id);
	}

	public User firstStudent() {
		return users.findAllByOrderByIdAsc()
			.stream()
			.filter(user -> user.getRole() == Role.STUDENT)
			.findFirst()
			.orElseThrow(() -> new IllegalStateException("No Student in the User roster"));
	}

}
