package mk.finki.ukim.emt.lab1.repository;

import mk.finki.ukim.emt.lab1.model.AuthLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthLogRepository extends JpaRepository<AuthLog, Long> {
}