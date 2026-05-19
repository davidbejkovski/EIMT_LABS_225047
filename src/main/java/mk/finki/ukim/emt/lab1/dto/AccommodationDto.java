package mk.finki.ukim.emt.lab1.dto;

import lombok.Data;

@Data
public class AccommodationDto {

    private String name;

    private String category;

    private Integer numRooms;

    private Long hostId;
}