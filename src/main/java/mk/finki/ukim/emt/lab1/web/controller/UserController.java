package mk.finki.ukim.emt.lab1.web.controller;

import mk.finki.ukim.emt.lab1.dto.UserResponseDto;
import mk.finki.ukim.emt.lab1.model.User;
import mk.finki.ukim.emt.lab1.repository.AuthLogRepository;
import mk.finki.ukim.emt.lab1.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import mk.finki.ukim.emt.lab1.model.AuthLog;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserRepository userRepository;
    private final AuthLogRepository authLogRepository;

    public UserController(UserRepository userRepository, AuthLogRepository authLogRepository) {
        this.userRepository = userRepository;
        this.authLogRepository = authLogRepository;
    }

    @GetMapping("/me")
    public UserResponseDto me(Authentication authentication) {
        String username = authentication.getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return new UserResponseDto(
                user.getId(),
                user.getName(),
                user.getUsername(),
                user.getRole()
        );
    }
    @GetMapping("/users/auth-logs")
    @PreAuthorize("hasRole('ADMIN')")
    public List<AuthLog> getAuthLogs() {
        return authLogRepository.findAll();
    }
}