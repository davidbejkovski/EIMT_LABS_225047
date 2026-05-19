package mk.finki.ukim.emt.lab1.config;

import jakarta.annotation.PostConstruct;
import mk.finki.ukim.emt.lab1.model.User;
import mk.finki.ukim.emt.lab1.model.enums.Role;
import mk.finki.ukim.emt.lab1.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializerForAdminUser {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializerForAdminUser(UserRepository userRepository,
                                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostConstruct
    public void init() {
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();

            admin.setName("Admin");
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin"));
            admin.setRole(Role.ROLE_ADMIN);

            userRepository.save(admin);
        }
    }
}