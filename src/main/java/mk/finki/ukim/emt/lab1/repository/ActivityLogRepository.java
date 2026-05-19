package mk.finki.ukim.emt.lab1.repository;

import mk.finki.ukim.emt.lab1.model.ActivityLog;
import mk.finki.ukim.emt.lab1.projection.PopularHostProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import mk.finki.ukim.emt.lab1.projection.PopularAccommodationProjection;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ActivityLogRepository extends JpaRepository<ActivityLog, Long> {

    @Query("""
    SELECT 
        a.accommodationName AS accommodationName,
        COUNT(a) AS totalRents
    FROM ActivityLog a
    WHERE a.eventType = 'ACCOMMODATION_RENTED'
    GROUP BY a.accommodationName
    ORDER BY totalRents DESC
""")
    List<PopularAccommodationProjection> findMostPopularAccommodations();

    @Query("""
    SELECT 
        CONCAT(h.name, ' ', h.surname) AS hostFullName,
        COUNT(al) AS totalRents
    FROM ActivityLog al
    JOIN Accommodation a ON a.name = al.accommodationName
    JOIN a.host h
    WHERE al.eventType = 'ACCOMMODATION_RENTED'
    GROUP BY h.name, h.surname
    ORDER BY totalRents DESC
""")
    List<PopularHostProjection> findMostPopularHosts();

}