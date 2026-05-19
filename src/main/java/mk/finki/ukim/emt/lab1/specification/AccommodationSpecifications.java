package mk.finki.ukim.emt.lab1.specification;

import jakarta.persistence.criteria.Join;
import mk.finki.ukim.emt.lab1.model.Accommodation;
import mk.finki.ukim.emt.lab1.model.Country;
import mk.finki.ukim.emt.lab1.model.Host;
import org.springframework.data.jpa.domain.Specification;

public class AccommodationSpecifications {

    public static Specification<Accommodation> hasCategory(Enum<?> category) {
        return (root, query, cb) ->
                category == null ? null : cb.equal(root.get("category"), category);
    }

    public static Specification<Accommodation> hasHostId(Long hostId) {
        return (root, query, cb) ->
                hostId == null ? null : cb.equal(root.get("host").get("id"), hostId);
    }

    public static Specification<Accommodation> hasCountryId(Long countryId) {
        return (root, query, cb) -> {
            if (countryId == null) return null;
            Join<Object, Object> hostJoin = root.join("host");
            Join<Object, Object> countryJoin = hostJoin.join("country");
            return cb.equal(countryJoin.get("id"), countryId);
        };
    }

    public static Specification<Accommodation> hasMinRooms(Integer minRooms) {
        return (root, query, cb) ->
                minRooms == null ? null : cb.greaterThanOrEqualTo(root.get("numRooms"), minRooms);
    }

    public static Specification<Accommodation> hasAvailableRooms(Boolean availableOnly) {
        return (root, query, cb) -> {
            if (availableOnly == null || !availableOnly) return null;
            return cb.greaterThan(root.get("numRooms"), 0);
        };
    }
}