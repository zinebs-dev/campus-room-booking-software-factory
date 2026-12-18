package edu.campus.booking.room;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RoomCatalogueController {

	private final RoomCatalogue roomCatalogue;

	public RoomCatalogueController(RoomCatalogue roomCatalogue) {
		this.roomCatalogue = roomCatalogue;
	}

	@GetMapping("/")
	public String homePage(Model model) {
		model.addAttribute("rooms", roomCatalogue.rooms());
		return "room/catalogue";
	}

}
