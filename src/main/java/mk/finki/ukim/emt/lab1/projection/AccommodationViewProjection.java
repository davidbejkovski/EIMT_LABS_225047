package mk.finki.ukim.emt.lab1.projection;

public interface AccommodationViewProjection {
    Long getId();
    String getAccommodationName();
    String getCategory();
    Integer getNumRooms();
    String getHostFullName();
    String getCountryName();
}