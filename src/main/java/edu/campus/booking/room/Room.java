package edu.campus.booking.room;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "room")
public class Room {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, unique = true, columnDefinition = "text")
	private String name;

	@Column(nullable = false, columnDefinition = "text")
	private String building;

	@Column(nullable = false)
	private int capacity;

	@Column(nullable = false, columnDefinition = "text")
	private String equipment;

	@Column(nullable = false)
	private boolean restricted;

	protected Room() {
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getBuilding() {
		return building;
	}

	public int getCapacity() {
		return capacity;
	}

	public String getEquipment() {
		return equipment;
	}

	public boolean isRestricted() {
		return restricted;
	}

}
