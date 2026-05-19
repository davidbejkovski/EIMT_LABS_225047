package mk.finki.ukim.emt.lab1.web.controller;

import mk.finki.ukim.emt.lab1.model.Accommodation;
import mk.finki.ukim.emt.lab1.dto.AccommodationDto;
import mk.finki.ukim.emt.lab1.dto.AccommodationListDto;
import mk.finki.ukim.emt.lab1.model.enums.Category;
import mk.finki.ukim.emt.lab1.service.AccommodationService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import mk.finki.ukim.emt.lab1.projection.AccommodationDetailsView;
import mk.finki.ukim.emt.lab1.projection.AccommodationShortView;
import mk.finki.ukim.emt.lab1.projection.AccommodationViewProjection;
import mk.finki.ukim.emt.lab1.projection.AccommodationStatsProjection;
import mk.finki.ukim.emt.lab1.projection.PopularAccommodationProjection;
import mk.finki.ukim.emt.lab1.projection.PopularHostProjection;

import java.util.List;

@RestController
@RequestMapping("/api/accommodations")
public class AccommodationController {

    private final AccommodationService service;

    public AccommodationController(AccommodationService service) {
        this.service = service;
    }

    @GetMapping
    public List<Accommodation> findAll() {
        return service.findAll();
    }

    @GetMapping("/search")
    public Page<AccommodationListDto> search(
            @RequestParam(required = false) Category category,
            @RequestParam(required = false) Long hostId,
            @RequestParam(required = false) Long countryId,
            @RequestParam(required = false) Integer minRooms,
            @RequestParam(required = false) Boolean availableOnly,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return service.search(category, hostId, countryId, minRooms, availableOnly, pageable);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Accommodation create(@RequestBody AccommodationDto dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Accommodation update(@PathVariable Long id,
                                @RequestBody AccommodationDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @PostMapping("/{id}/rent")
    @PreAuthorize("hasRole('ADMIN')")
    public void rent(@PathVariable Long id) {
        service.rent(id);
    }
    @GetMapping("/projection/short")
    public List<AccommodationShortView> getShortProjection() {
        return service.findAllShortView();
    }

    @GetMapping("/projection/details")
    public List<AccommodationDetailsView> getDetailsProjection() {
        return service.findAllDetailsView();
    }

    @GetMapping("/entity-graph")
    public List<Accommodation> findAllWithEntityGraph() {
        return service.findAllWithHostAndCountry();
    }
    @GetMapping("/view")
    public List<AccommodationViewProjection> getAllFromView() {
        return service.findAllFromView();
    }
    @GetMapping("/stats")
    public List<AccommodationStatsProjection> getStats() {
        return service.findAllStats();
    }
    @GetMapping("/popular/accommodations")
    public List<PopularAccommodationProjection> getPopularAccommodations() {
        return service.getMostPopularAccommodations();
    }

    @GetMapping("/popular/hosts")
    public List<PopularHostProjection> getPopularHosts() {
        return service.getMostPopularHosts();
    }

    @GetMapping("/{id}")
    public Accommodation findById(@PathVariable Long id) {
        return service.findById(id);
    }
}