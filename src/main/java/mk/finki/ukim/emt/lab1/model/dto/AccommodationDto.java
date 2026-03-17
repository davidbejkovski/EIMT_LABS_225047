package mk.finki.ukim.emt.lab1.model.dto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


public class AccommodationDto {

    @NotNull
    private String name;

    @NotNull
    private String category;

    @NotNull
    private Long hostId;

    @Positive
    private Integer numRooms;

    // getters setters


    public @NotNull String getName() {
        return name;
    }

    public @NotNull Long getHostId() {
        return hostId;
    }

    public @NotNull String getCategory() {
        return category;
    }

    public @Positive Integer getNumRooms() {
        return numRooms;
    }

    public void setName(@NotNull String name) {
        this.name = name;
    }

    public void setCategory(@NotNull String category) {
        this.category = category;
    }

    public void setHostId(@NotNull Long hostId) {
        this.hostId = hostId;
    }

    public void setNumRooms(@Positive Integer numRooms) {
        this.numRooms = numRooms;
    }
}