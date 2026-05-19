package mk.finki.ukim.emt.lab1.dto;

import lombok.Data;
import mk.finki.ukim.emt.lab1.model.enums.Category;

@Data
public class AccommodationFilterDto {
    private Category category;
    private Long hostId;
    private Long countryId;
    private Integer minRooms;
    private Boolean availableOnly;
}