package mk.finki.ukim.emt.lab1.web.controller;

import mk.finki.ukim.emt.lab1.model.Country;
import mk.finki.ukim.emt.lab1.model.Host;
import mk.finki.ukim.emt.lab1.repository.CountryRepository;
import mk.finki.ukim.emt.lab1.repository.HostRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/hosts")
public class HostController {

    private final HostRepository hostRepository;
    private final CountryRepository countryRepository;

    public HostController(HostRepository hostRepository,
                          CountryRepository countryRepository) {
        this.hostRepository = hostRepository;
        this.countryRepository = countryRepository;
    }

    @GetMapping
    public List<Host> findAll() {
        return hostRepository.findAll();
    }

    @GetMapping("/{id}")
    public Host findById(@PathVariable Long id) {
        return hostRepository.findById(id).orElseThrow();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Host create(@RequestBody HostRequest request) {
        Country country = countryRepository.findById(request.countryId()).orElseThrow();

        Host host = new Host();
        host.setName(request.name());
        host.setSurname(request.surname());
        host.setCountry(country);
        host.setCreatedAt(LocalDateTime.now());
        host.setUpdatedAt(LocalDateTime.now());

        return hostRepository.save(host);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Host update(@PathVariable Long id, @RequestBody HostRequest request) {
        Host host = hostRepository.findById(id).orElseThrow();
        Country country = countryRepository.findById(request.countryId()).orElseThrow();

        host.setName(request.name());
        host.setSurname(request.surname());
        host.setCountry(country);
        host.setUpdatedAt(LocalDateTime.now());

        return hostRepository.save(host);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable Long id) {
        hostRepository.deleteById(id);
    }

    public record HostRequest(
            String name,
            String surname,
            Long countryId
    ) {}
}