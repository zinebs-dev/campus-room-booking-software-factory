package edu.campus.booking.booking;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class DayViewController {

	private final DayViewService dayViewService;

	public DayViewController(DayViewService dayViewService) {
		this.dayViewService = dayViewService;
	}

	@GetMapping("/")
	public ModelAndView dayView(@RequestParam(name = "date", required = false) String dateParam) {
		DayViewRange range = dayViewService.range();
		LocalDate selectedDate;
		if (dateParam == null || dateParam.isBlank()) {
			selectedDate = range.from();
		}
		else {
			try {
				selectedDate = LocalDate.parse(dateParam);
			}
			catch (DateTimeParseException ex) {
				return refused(range);
			}
		}
		if (!range.contains(selectedDate)) {
			return refused(range);
		}

		ModelAndView modelAndView = new ModelAndView("booking/day-view");
		modelAndView.addObject("selectedDate", selectedDate);
		modelAndView.addObject("selectableDates", range.dates());
		modelAndView.addObject("rooms", dayViewService.roomsFor(selectedDate));
		modelAndView.addObject("bookingDate", selectedDate.toString());
		modelAndView.addObject("bookingRoom", null);
		modelAndView.addObject("bookingStart", "");
		modelAndView.addObject("bookingEnd", "");
		return modelAndView;
	}

	private ModelAndView refused(DayViewRange range) {
		ModelAndView modelAndView = new ModelAndView("booking/date-refused");
		modelAndView.setStatus(HttpStatus.BAD_REQUEST);
		modelAndView.addObject("allowedFrom", range.from());
		modelAndView.addObject("allowedTo", range.to());
		return modelAndView;
	}

}
