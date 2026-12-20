package edu.campus.booking.room;

import java.util.List;
import java.util.Optional;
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

	public Optional<Room> findByName(String name) {
		return rooms.findByName(name);
	}

}
