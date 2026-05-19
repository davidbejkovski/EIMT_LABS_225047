package mk.finki.ukim.emt.lab1.projection;

import java.math.BigDecimal;

public interface AccommodationStatsProjection {
    String getCategory();
    Long getTotalAccommodations();
    Integer getTotalRooms();
    BigDecimal getAvgRooms();
}