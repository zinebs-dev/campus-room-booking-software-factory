package edu.campus.booking.booking;

import edu.campus.booking.room.Room;
import java.util.List;
import java.util.stream.Collectors;

public record RoomDay(Room room, List<TimeBand> occupied, List<TimeBand> available) {

	public String getOccupiedText() {
		return occupied.stream().map(TimeBand::text).collect(Collectors.joining(", "));
	}

	public String getAvailableText() {
		return available.stream().map(TimeBand::text).collect(Collectors.joining(", "));
	}

}
