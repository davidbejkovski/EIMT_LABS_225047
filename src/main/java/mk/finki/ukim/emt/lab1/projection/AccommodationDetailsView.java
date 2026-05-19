package mk.finki.ukim.emt.lab1.projection;

import mk.finki.ukim.emt.lab1.model.enums.Category;

public interface AccommodationDetailsView {
    Long getId();
    String getName();
    Category getCategory();
    Integer getNumRooms();
    String getHostName();
    String getHostSurname();
    String getCountryName();
}