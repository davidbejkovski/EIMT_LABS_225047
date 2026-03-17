package mk.finki.ukim.emt.lab1.repository;

import mk.finki.ukim.emt.lab1.model.Country;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CountryRepository extends JpaRepository<Country, Long> {
}