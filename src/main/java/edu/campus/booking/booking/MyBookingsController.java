package edu.campus.booking.booking;

import edu.campus.booking.user.CurrentUserProvider;
import edu.campus.booking.user.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class MyBookingsController {

	private final MyBookingsService myBookingsService;
	private final BookingService bookingService;
	private final CurrentUserProvider currentUserProvider;

	public MyBookingsController(MyBookingsService myBookingsService, BookingService bookingService,
			CurrentUserProvider currentUserProvider) {
		this.myBookingsService = myBookingsService;
		this.bookingService = bookingService;
		this.currentUserProvider = currentUserProvider;
	}

	@GetMapping("/bookings")
	public ModelAndView myBookings(HttpSession session) {
		return render(currentUserProvider.currentUser(session), null, HttpStatus.OK);
	}

	@PostMapping("/bookings/{id}/cancel")
	public ModelAndView cancel(@PathVariable long id, HttpSession session) {
		User currentUser = currentUserProvider.currentUser(session);
		try {
			bookingService.cancelBooking(currentUser, id);
		}
		catch (CancelBookingException ex) {
			return render(currentUser, ex.getMessage(), HttpStatus.BAD_REQUEST);
		}
		ModelAndView redirect = new ModelAndView("redirect:/bookings");
		redirect.setStatus(HttpStatus.SEE_OTHER);
		return redirect;
	}

	private ModelAndView render(User currentUser, String cancelRefusal, HttpStatus status) {
		MyBookings myBookings = myBookingsService.forUser(currentUser);
		ModelAndView modelAndView = new ModelAndView("booking/my-bookings");
		modelAndView.addObject("upcomingBookings", myBookings.upcoming());
		modelAndView.addObject("pastBookings", myBookings.past());
		if (cancelRefusal != null) {
			modelAndView.addObject("cancelRefusal", cancelRefusal);
		}
		modelAndView.setStatus(status);
		return modelAndView;
	}

}
