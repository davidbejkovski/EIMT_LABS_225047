package mk.finki.ukim.emt.lab1.web.controller;


import mk.finki.ukim.emt.lab1.model.Accommodation;
import mk.finki.ukim.emt.lab1.model.dto.AccommodationDto;
import mk.finki.ukim.emt.lab1.service.s.AccommodationService;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping
    public Accommodation create(@RequestBody AccommodationDto dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public Accommodation update(@PathVariable Long id,
                                @RequestBody AccommodationDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @PostMapping("/{id}/rent")
    public void rent(@PathVariable Long id) {
        service.rent(id);
    }
}
