package mk.finki.ukim.emt.lab1.repository;

import mk.finki.ukim.emt.lab1.model.Accommodation;
import mk.finki.ukim.emt.lab1.projection.AccommodationStatsProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AccommodationStatsRepository extends JpaRepository<Accommodation, Long> {

    @Query(value = """
        SELECT
            category AS category,
            total_accommodations AS totalAccommodations,
            total_rooms AS totalRooms,
            avg_rooms AS avgRooms
        FROM accommodation_stats_mv
        """, nativeQuery = true)
    List<AccommodationStatsProjection> findAllStats();
}