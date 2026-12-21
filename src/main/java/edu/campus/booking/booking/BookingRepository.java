package edu.campus.booking.booking;

import java.time.Instant;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BookingRepository extends JpaRepository<Booking, Long> {

	@Query("""
		select new edu.campus.booking.booking.Occupancy(r.id, b.start, b.end)
		from Booking b
		join b.room r
		where b.cancelled = false
		  and b.start < :dayEnd
		  and b.end > :dayStart
		order by b.start asc
		""")
	List<Occupancy> findOccupancy(@Param("dayStart") Instant dayStart, @Param("dayEnd") Instant dayEnd);

	List<Booking> findByRoomIdAndCancelledFalseOrderByStartAsc(Long roomId);

	List<Booking> findByUserIdOrderByStartAsc(Long userId);

}
