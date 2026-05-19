package mk.finki.ukim.emt.lab1.web.controller;

import mk.finki.ukim.emt.lab1.model.Country;
import mk.finki.ukim.emt.lab1.repository.CountryRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/countries")
public class CountryController {

    private final CountryRepository countryRepository;

    public CountryController(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    @GetMapping
    public List<Country> findAll() {
        return countryRepository.findAll();
    }

    @GetMapping("/{id}")
    public Country findById(@PathVariable Long id) {
        return countryRepository.findById(id).orElseThrow();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Country create(@RequestBody Country country) {
        return countryRepository.save(country);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Country update(@PathVariable Long id, @RequestBody Country request) {
        Country country = countryRepository.findById(id).orElseThrow();

        country.setName(request.getName());
        country.setContinent(request.getContinent());

        return countryRepository.save(country);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable Long id) {
        countryRepository.deleteById(id);
    }
}