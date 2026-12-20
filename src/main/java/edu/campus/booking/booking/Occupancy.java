package edu.campus.booking.booking;

import java.time.Instant;

public record Occupancy(Long roomId, Instant start, Instant end) {

}
