package edu.campus.booking.booking;

import edu.campus.booking.room.Room;
import edu.campus.booking.user.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

@Entity
@Table(name = "booking")
public class Booking {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "room_id", nullable = false)
	private Room room;

	@Column(name = "start_time", nullable = false)
	private Instant start;

	@Column(name = "end_time", nullable = false)
	private Instant end;

	@Column(nullable = false)
	private boolean cancelled;

	protected Booking() {
	}

	public Booking(User user, Room room, Instant start, Instant end) {
		this.user = user;
		this.room = room;
		this.start = start;
		this.end = end;
		this.cancelled = false;
	}

	public Long getId() {
		return id;
	}

	public User getUser() {
		return user;
	}

	public Room getRoom() {
		return room;
	}

	public Instant getStart() {
		return start;
	}

	public Instant getEnd() {
		return end;
	}

	public boolean isCancelled() {
		return cancelled;
	}

	public void cancel() {
		this.cancelled = true;
	}

	public LocalDate dateIn(ZoneId campusTimezone) {
		return start.atZone(campusTimezone).toLocalDate();
	}

}
