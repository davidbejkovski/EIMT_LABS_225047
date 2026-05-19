package mk.finki.ukim.emt.lab1.repository;

import mk.finki.ukim.emt.lab1.model.Accommodation;
import mk.finki.ukim.emt.lab1.projection.AccommodationDetailsView;
import mk.finki.ukim.emt.lab1.projection.AccommodationShortView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.EntityGraph;
import mk.finki.ukim.emt.lab1.projection.AccommodationViewProjection;

import java.util.List;

public interface AccommodationRepository extends JpaRepository<Accommodation, Long>, JpaSpecificationExecutor<Accommodation> {

    @Query("""
        select a.id as id,
               a.name as name,
               a.category as category,
               a.numRooms as numRooms
        from Accommodation a
    """)
    List<AccommodationShortView> findAllShortView();

    @Query("""
        select a.id as id,
               a.name as name,
               a.category as category,
               a.numRooms as numRooms,
               h.name as hostName,
               h.surname as hostSurname,
               c.name as countryName
        from Accommodation a
        join a.host h
        join h.country c
    """)
    List<AccommodationDetailsView> findAllDetailsView();

    @EntityGraph(attributePaths = {"host", "host.country"})
    @Query("select a from Accommodation a")
    List<Accommodation> findAllWithHostAndCountry();

    @Query(value = """
    SELECT
        av.id AS id,
        av.accommodation_name AS accommodationName,
        av.category AS category,
        av.num_rooms AS numRooms,
        av.host_full_name AS hostFullName,
        av.country_name AS countryName
    FROM accommodation_view av
    """, nativeQuery = true)
    List<AccommodationViewProjection> findAllFromView();
}