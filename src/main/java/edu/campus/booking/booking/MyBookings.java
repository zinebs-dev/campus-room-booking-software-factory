package edu.campus.booking.booking;

import java.util.List;

public record MyBookings(List<MyBooking> upcoming, List<MyBooking> past) {
}
