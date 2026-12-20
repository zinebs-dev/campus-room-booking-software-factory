package edu.campus.booking.booking;

import edu.campus.booking.room.Room;
import edu.campus.booking.room.RoomCatalogue;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class DayViewService {

	private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm");

	private final RoomCatalogue roomCatalogue;
	private final BookingRepository bookings;
	private final Clock clock;
	private final ZoneId campusTimezone;
	private final BookingProperties properties;

	public DayViewService(RoomCatalogue roomCatalogue, BookingRepository bookings, Clock clock,
			ZoneId campusTimezone, BookingProperties properties) {
		this.roomCatalogue = roomCatalogue;
		this.bookings = bookings;
		this.clock = clock;
		this.campusTimezone = campusTimezone;
		this.properties = properties;
	}

	public DayViewRange range() {
		LocalDate today = LocalDate.now(clock.withZone(campusTimezone));
		return new DayViewRange(today, today.plusDays(properties.getHorizonDays()));
	}

	public List<RoomDay> roomsFor(LocalDate date) {
		Instant dayStart = date.atStartOfDay(campusTimezone).toInstant();
		Instant dayEnd = date.plusDays(1).atStartOfDay(campusTimezone).toInstant();
		Map<Long, List<Occupancy>> occupanciesByRoom = bookings.findOccupancy(dayStart, dayEnd)
			.stream()
			.collect(Collectors.groupingBy(Occupancy::roomId));
		return roomCatalogue.rooms()
			.stream()
			.map(room -> roomDay(room, occupanciesByRoom.getOrDefault(room.getId(), List.of()),
					dayStart, dayEnd))
			.toList();
	}

	private RoomDay roomDay(Room room, List<Occupancy> occupancies, Instant dayStart, Instant dayEnd) {
		List<Occupancy> sorted = occupancies.stream()
			.sorted(Comparator.comparing(Occupancy::start))
			.toList();
		List<TimeBand> occupied = new ArrayList<>();
		List<TimeBand> available = new ArrayList<>();
		Instant cursor = dayStart;
		for (Occupancy occupancy : sorted) {
			Instant start = occupancy.start().isBefore(dayStart) ? dayStart : occupancy.start();
			Instant end = occupancy.end().isAfter(dayEnd) ? dayEnd : occupancy.end();
			if (!end.isAfter(start)) {
				continue;
			}
			occupied.add(new TimeBand(format(start, dayStart, dayEnd), format(end, dayStart, dayEnd)));
			if (start.isAfter(cursor)) {
				available.add(new TimeBand(format(cursor, dayStart, dayEnd), format(start, dayStart, dayEnd)));
			}
			if (end.isAfter(cursor)) {
				cursor = end;
			}
		}
		if (cursor.isBefore(dayEnd)) {
			available.add(new TimeBand(format(cursor, dayStart, dayEnd), format(dayEnd, dayStart, dayEnd)));
		}
		return new RoomDay(room, occupied, available);
	}

	private String format(Instant instant, Instant dayStart, Instant dayEnd) {
		if (instant.equals(dayEnd)) {
			return "24:00";
		}
		if (instant.equals(dayStart)) {
			return "00:00";
		}
		return TIME_FORMAT.format(instant.atZone(campusTimezone));
	}

}
