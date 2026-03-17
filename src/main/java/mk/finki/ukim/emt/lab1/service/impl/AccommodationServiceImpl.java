package mk.finki.ukim.emt.lab1.service.impl;

import lombok.RequiredArgsConstructor;
import mk.finki.ukim.emt.lab1.model.Accommodation;
import mk.finki.ukim.emt.lab1.model.Host;
import mk.finki.ukim.emt.lab1.model.dto.AccommodationDto;
import mk.finki.ukim.emt.lab1.model.enums.Category;
import mk.finki.ukim.emt.lab1.model.enums.Condition;
import mk.finki.ukim.emt.lab1.repository.AccommodationRepository;
import mk.finki.ukim.emt.lab1.repository.HostRepository;
import mk.finki.ukim.emt.lab1.service.s.AccommodationService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AccommodationServiceImpl implements AccommodationService {
    private final AccommodationRepository accommodationRepository;
    private final HostRepository hostRepository;
    public AccommodationServiceImpl(AccommodationRepository accommodationRepository,
                                    HostRepository hostRepository) {
        this.accommodationRepository = accommodationRepository;
        this.hostRepository = hostRepository;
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

        return accommodationRepository.save(a);
    }

    @Override
    public void delete(Long id) {
        accommodationRepository.deleteById(id);
    }

    @Override
    public void rent(Long id) {

        Accommodation a = accommodationRepository.findById(id).orElseThrow();

        a.setRented(true);

        accommodationRepository.save(a);
    }
}
