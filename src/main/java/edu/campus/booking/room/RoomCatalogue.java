package edu.campus.booking.room;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class RoomCatalogue {

	private final RoomRepository rooms;

	public RoomCatalogue(RoomRepository rooms) {
		this.rooms = rooms;
	}

	public List<Room> rooms() {
		return rooms.findAllByOrderByIdAsc();
	}

}
