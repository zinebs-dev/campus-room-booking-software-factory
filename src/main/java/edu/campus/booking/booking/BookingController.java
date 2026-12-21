package edu.campus.booking.booking;

import edu.campus.booking.room.Room;
import edu.campus.booking.room.RoomCatalogue;
import edu.campus.booking.user.CurrentUserProvider;
import edu.campus.booking.user.User;
import jakarta.servlet.http.HttpSession;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class BookingController {

	private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm");

	private final BookingRules bookingRules;
	private final BookingService bookingService;
	private final RoomCatalogue roomCatalogue;
	private final DayViewService dayViewService;
	private final CurrentUserProvider currentUserProvider;
	private final ZoneId campusTimezone;

	public BookingController(BookingRules bookingRules, BookingService bookingService, RoomCatalogue roomCatalogue,
			DayViewService dayViewService, CurrentUserProvider currentUserProvider, ZoneId campusTimezone) {
		this.bookingRules = bookingRules;
		this.bookingService = bookingService;
		this.roomCatalogue = roomCatalogue;
		this.dayViewService = dayViewService;
		this.currentUserProvider = currentUserProvider;
		this.campusTimezone = campusTimezone;
	}

	@PostMapping("/bookings")
	public ModelAndView book(@RequestParam(name = "room", required = false) String roomParam,
			@RequestParam(name = "date", required = false) String dateParam,
			@RequestParam(name = "start", required = false) String startParam,
			@RequestParam(name = "end", required = false) String endParam,
			HttpSession session) {
		LocalDate requestedDate = parseDate(dateParam);
		LocalTime startTime = parseTime(startParam);
		LocalTime endTime = parseTime(endParam);
		Room room = roomParam == null ? null : roomCatalogue.findByName(roomParam).orElse(null);

		Optional<String> fieldValidationError = fieldValidationError(
			requestedDate, startTime, endTime, room);
		if (fieldValidationError.isPresent()) {
			LocalDate renderedDate = requestedDate != null ? requestedDate : dayViewService.range().from();
			ModelAndView refused = dayView(renderedDate, dateParam, roomParam, startParam, endParam);
			refused.addObject("fieldValidationError", fieldValidationError.get());
			refused.setStatus(HttpStatus.BAD_REQUEST);
			return refused;
		}

		User currentUser = currentUserProvider.currentUser(session);
		Optional<String> restrictedRoomRefusal = BookingRules.restrictedRoomRefusal(currentUser.getRole(),
			room.isRestricted());
		if (restrictedRoomRefusal.isPresent()) {
			ModelAndView refused = dayView(requestedDate, dateParam, room.getName(), startParam, endParam);
			refused.addObject("restrictedRoomRefusal", restrictedRoomRefusal.get());
			refused.setStatus(HttpStatus.BAD_REQUEST);
			return refused;
		}

		Instant start = LocalDateTime.of(requestedDate, startTime).atZone(campusTimezone).toInstant();
		Instant end = LocalDateTime.of(requestedDate, endTime).atZone(campusTimezone).toInstant();
		Booking booking;
		try {
			booking = bookingService.createBooking(currentUser, room, start, end);
		}
		catch (DoubleBookingException ex) {
			ModelAndView refused = dayView(requestedDate, dateParam, room.getName(), startParam, endParam);
			refused.addObject("doubleBookingRefusal", ex.getMessage());
			refused.setStatus(HttpStatus.BAD_REQUEST);
			return refused;
		}

		ModelAndView confirmed = dayView(requestedDate, requestedDate.toString(), room.getName(),
			TIME_FORMAT.format(startTime), TIME_FORMAT.format(endTime));
		confirmed.addObject("bookingConfirmation", confirmation(booking, room));
		return confirmed;
	}

	private Optional<String> fieldValidationError(LocalDate date, LocalTime start, LocalTime end, Room room) {
		if (room == null) {
			return Optional.of("Choose a Room.");
		}
		if (date == null || start == null || end == null) {
			return Optional.of("Enter a valid date, start and end on the 30-minute grid.");
		}
		return bookingRules.validate(LocalDateTime.of(date, start), LocalDateTime.of(date, end));
	}

	private String confirmation(Booking booking, Room room) {
		String date = booking.dateIn(campusTimezone).toString();
		String start = TIME_FORMAT.format(booking.getStart().atZone(campusTimezone).toLocalTime());
		String end = TIME_FORMAT.format(booking.getEnd().atZone(campusTimezone).toLocalTime());
		return "Booking confirmed: " + room.getName() + " on " + date + " from " + start + " to " + end + ".";
	}

	private ModelAndView dayView(LocalDate selectedDate, String dateValue, String roomValue, String startValue,
			String endValue) {
		DayViewRange range = dayViewService.range();
		ModelAndView modelAndView = new ModelAndView("booking/day-view");
		modelAndView.addObject("selectedDate", selectedDate);
		modelAndView.addObject("selectableDates", range.dates());
		modelAndView.addObject("rooms", dayViewService.roomsFor(selectedDate));
		modelAndView.addObject("bookingDate", dateValue != null ? dateValue : selectedDate.toString());
		modelAndView.addObject("bookingRoom", roomValue);
		modelAndView.addObject("bookingStart", startValue != null ? startValue : "");
		modelAndView.addObject("bookingEnd", endValue != null ? endValue : "");
		return modelAndView;
	}

	private LocalDate parseDate(String value) {
		if (value == null || value.isBlank()) {
			return null;
		}
		try {
			return LocalDate.parse(value);
		}
		catch (DateTimeParseException ex) {
			return null;
		}
	}

	private LocalTime parseTime(String value) {
		if (value == null || value.isBlank()) {
			return null;
		}
		try {
			return LocalTime.parse(value, TIME_FORMAT);
		}
		catch (DateTimeParseException ex) {
			return null;
		}
	}

}
