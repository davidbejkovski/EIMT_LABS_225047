package mk.finki.ukim.emt.lab1.projection;

import mk.finki.ukim.emt.lab1.model.enums.Category;

public interface AccommodationShortView {
    Long getId();
    String getName();
    Category getCategory();
    Integer getNumRooms();
}