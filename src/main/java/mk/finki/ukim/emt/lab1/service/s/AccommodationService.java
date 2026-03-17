package mk.finki.ukim.emt.lab1.service.s;

import mk.finki.ukim.emt.lab1.model.Accommodation;
import mk.finki.ukim.emt.lab1.model.dto.AccommodationDto;

import java.util.List;

public interface AccommodationService {
    List<Accommodation> findAll();

    Accommodation create(AccommodationDto dto);

    Accommodation update(Long id, AccommodationDto dto);

    void delete(Long id);

    void rent(Long id);
}
