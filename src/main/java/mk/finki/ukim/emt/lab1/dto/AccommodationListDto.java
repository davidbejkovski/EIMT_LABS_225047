package mk.finki.ukim.emt.lab1.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import mk.finki.ukim.emt.lab1.model.enums.Category;


@Data
@AllArgsConstructor
public class AccommodationListDto {
    private Long id;
    private String name;
    private Category category;
    private Integer numRooms;
    private String hostFullName;
    private String countryName;
}