package mk.finki.ukim.emt.lab1.service;

import mk.finki.ukim.emt.lab1.model.Accommodation;
import mk.finki.ukim.emt.lab1.dto.AccommodationDto;
import mk.finki.ukim.emt.lab1.dto.AccommodationListDto;
import mk.finki.ukim.emt.lab1.model.enums.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import mk.finki.ukim.emt.lab1.projection.AccommodationDetailsView;
import mk.finki.ukim.emt.lab1.projection.AccommodationShortView;
import mk.finki.ukim.emt.lab1.projection.AccommodationViewProjection;
import mk.finki.ukim.emt.lab1.projection.AccommodationStatsProjection;
import mk.finki.ukim.emt.lab1.projection.PopularAccommodationProjection;
import mk.finki.ukim.emt.lab1.projection.PopularHostProjection;
import java.util.List;

public interface AccommodationService {

    List<Accommodation> findAll();

    Accommodation create(AccommodationDto dto);

    Accommodation update(Long id, AccommodationDto dto);

    void delete(Long id);

    void rent(Long id);

    Page<AccommodationListDto> search(
            Category category,
            Long hostId,
            Long countryId,
            Integer minRooms,
            Boolean availableOnly,
            Pageable pageable
    );
    List<AccommodationShortView> findAllShortView();

    List<AccommodationDetailsView> findAllDetailsView();

    List<Accommodation> findAllWithHostAndCountry();
    List<AccommodationViewProjection> findAllFromView();
    List<AccommodationStatsProjection> findAllStats();
    List<PopularAccommodationProjection> getMostPopularAccommodations();
    List<PopularHostProjection> getMostPopularHosts();
    Accommodation findById(Long id);
}