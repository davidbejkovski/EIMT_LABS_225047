package mk.finki.ukim.emt.lab1.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class AuthLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    @Column(length = 2000)
    private String token;

    private LocalDateTime issuedAt;

    private LocalDateTime expiresAt;
}