package mk.finki.ukim.emt.lab1.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import mk.finki.ukim.emt.lab1.model.enums.Category;
import mk.finki.ukim.emt.lab1.model.enums.Condition;
import java.time.LocalDateTime;

@Getter
@Entity
@Data
public class Accommodation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private String name;

    @Enumerated(EnumType.STRING)
    private Category category;

    @Enumerated(EnumType.STRING)
    private Condition condition;

    @ManyToOne
    private Host host;

    private Integer numRooms;

    private boolean rented;

    public Accommodation() {}

    public void setId(Long id) {
        this.id = id;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setCondition(Condition condition) {
        this.condition = condition;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHost(Host host) {
        this.host = host;
    }

    public void setNumRooms(Integer numRooms) {
        this.numRooms = numRooms;
    }

    public void setRented(boolean rented) {
        this.rented = rented;
    }
}