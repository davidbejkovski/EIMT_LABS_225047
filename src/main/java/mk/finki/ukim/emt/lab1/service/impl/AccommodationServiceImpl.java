package mk.finki.ukim.emt.lab1.service.impl;

import mk.finki.ukim.emt.lab1.model.Accommodation;
import mk.finki.ukim.emt.lab1.model.Host;
import mk.finki.ukim.emt.lab1.dto.AccommodationDto;
import mk.finki.ukim.emt.lab1.dto.AccommodationListDto;
import mk.finki.ukim.emt.lab1.model.enums.Category;
import mk.finki.ukim.emt.lab1.model.enums.Condition;
import mk.finki.ukim.emt.lab1.projection.*;
import mk.finki.ukim.emt.lab1.repository.AccommodationRepository;
import mk.finki.ukim.emt.lab1.repository.ActivityLogRepository;
import mk.finki.ukim.emt.lab1.repository.HostRepository;
import mk.finki.ukim.emt.lab1.service.AccommodationService;
import mk.finki.ukim.emt.lab1.specification.AccommodationSpecifications;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import mk.finki.ukim.emt.lab1.repository.AccommodationStatsRepository;
import mk.finki.ukim.emt.lab1.event.AccommodationRentedEvent;
import org.springframework.context.ApplicationEventPublisher;
import mk.finki.ukim.emt.lab1.security.SecurityUtils;
import mk.finki.ukim.emt.lab1.model.User;
import mk.finki.ukim.emt.lab1.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AccommodationServiceImpl implements AccommodationService {

    private final AccommodationRepository accommodationRepository;
    private final HostRepository hostRepository;
    private final AccommodationStatsRepository accommodationStatsRepository;
    private final ApplicationEventPublisher eventPublisher;
    private final ActivityLogRepository activityLogRepository;
    private final UserRepository userRepository;

    public AccommodationServiceImpl(AccommodationRepository accommodationRepository,
                                    HostRepository hostRepository, AccommodationStatsRepository accommodationStatsRepository, ApplicationEventPublisher eventPublisher,
                                    ActivityLogRepository activityLogRepository, UserRepository userRepository) {
        this.accommodationRepository = accommodationRepository;
        this.hostRepository = hostRepository;
        this.accommodationStatsRepository = accommodationStatsRepository;
        this.eventPublisher = eventPublisher;
        this.activityLogRepository = activityLogRepository;
        this.userRepository = userRepository;
    }

    @Override
    public List<Accommodation> findAll() {
        return accommodationRepository.findAll();
    }

    @Override
    public Accommodation create(AccommodationDto dto) {
        Host host = hostRepository.findById(dto.getHostId()).orElseThrow();

        Accommodation a = new Accommodation();
        a.setName(dto.getName());
        a.setCategory(Category.valueOf(dto.getCategory()));
        a.setNumRooms(dto.getNumRooms());
        a.setHost(host);
        a.setCondition(Condition.GOOD);
        a.setCreatedAt(LocalDateTime.now());
        a.setUpdatedAt(LocalDateTime.now());
        a.setRented(false);

        return accommodationRepository.save(a);
    }

    @Override
    public Accommodation update(Long id, AccommodationDto dto) {
        Accommodation a = accommodationRepository.findById(id).orElseThrow();
        Host host = hostRepository.findById(dto.getHostId()).orElseThrow();

        a.setName(dto.getName());
        a.setCategory(Category.valueOf(dto.getCategory()));
        a.setNumRooms(dto.getNumRooms());
        a.setHost(host);
        a.setUpdatedAt(LocalDateTime.now());

        if (a.getNumRooms() != null && a.getNumRooms() == 0) {
            a.setRented(true);
        } else {
            a.setRented(false);
        }

        return accommodationRepository.save(a);
    }

    @Override
    public void delete(Long id) {
        accommodationRepository.deleteById(id);
    }

    @Override
    public void rent(Long id) {
        Accommodation a = accommodationRepository.findById(id).orElseThrow();

        String username = SecurityUtils.getCurrentUsername();

        User user = userRepository.findByUsername(username)
                .orElseThrow();

        a.setRented(true);

        // OPTIONAL: можеш да запишеш кој го изнајмил
        System.out.println("Accommodation rented by: " + user.getUsername());

        accommodationRepository.save(a);
    }

    @Override
    public Page<AccommodationListDto> search(Category category,
                                             Long hostId,
                                             Long countryId,
                                             Integer minRooms,
                                             Boolean availableOnly,
                                             Pageable pageable) {

        Specification<Accommodation> spec = Specification
                .where(AccommodationSpecifications.hasCategory(category))
                .and(AccommodationSpecifications.hasHostId(hostId))
                .and(AccommodationSpecifications.hasCountryId(countryId))
                .and(AccommodationSpecifications.hasMinRooms(minRooms))
                .and(AccommodationSpecifications.hasAvailableRooms(availableOnly));

        return accommodationRepository.findAll(spec, pageable)
                .map(a -> new AccommodationListDto(
                        a.getId(),
                        a.getName(),
                        a.getCategory(),
                        a.getNumRooms(),
                        a.getHost().getName() + " " + a.getHost().getSurname(),
                        a.getHost().getCountry().getName()
                ));
    }
    @Override
    public List<AccommodationShortView> findAllShortView() {
        return accommodationRepository.findAllShortView();
    }

    @Override
    public List<AccommodationDetailsView> findAllDetailsView() {
        return accommodationRepository.findAllDetailsView();
    }

    @Override
    public List<Accommodation> findAllWithHostAndCountry() {
        return accommodationRepository.findAllWithHostAndCountry();
    }
    @Override
    public List<AccommodationViewProjection> findAllFromView() {
        return accommodationRepository.findAllFromView();
    }

    @Override
    public List<AccommodationStatsProjection> findAllStats() {
        return accommodationStatsRepository.findAllStats();
    }

    @Override
    public List<PopularAccommodationProjection> getMostPopularAccommodations() {
        return activityLogRepository.findMostPopularAccommodations();
    }

    @Override
    public List<PopularHostProjection> getMostPopularHosts() {
       return activityLogRepository.findMostPopularHosts();
    }

    @Override
    public Accommodation findById(Long id) {
        return accommodationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Accommodation not found"));
    }
}