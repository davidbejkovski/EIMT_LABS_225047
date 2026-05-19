package mk.finki.ukim.emt.lab1.web.controller;

import mk.finki.ukim.emt.lab1.dto.AuthResponseDto;
import mk.finki.ukim.emt.lab1.dto.LoginDto;
import mk.finki.ukim.emt.lab1.dto.RegisterDto;
import mk.finki.ukim.emt.lab1.model.User;
import mk.finki.ukim.emt.lab1.model.enums.Role;
import mk.finki.ukim.emt.lab1.repository.AuthLogRepository;
import mk.finki.ukim.emt.lab1.repository.UserRepository;
import mk.finki.ukim.emt.lab1.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import mk.finki.ukim.emt.lab1.model.AuthLog;


import java.time.LocalDateTime;
import java.time.ZoneId;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final AuthLogRepository authLogRepository;

    public AuthController(UserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          AuthenticationManager authenticationManager,
                          JwtService jwtService, AuthLogRepository authLogRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.authLogRepository = authLogRepository;
    }

    @PostMapping("/register")
    public AuthResponseDto register(@RequestBody RegisterDto dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(Role.ROLE_USER);

        userRepository.save(user);

        String token = jwtService.generateToken(user.getUsername());
        saveAuthLog(user.getUsername(), token);

        return new AuthResponseDto(token);
    }

    @PostMapping("/login")
    public AuthResponseDto login(@RequestBody LoginDto dto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        dto.getUsername(),
                        dto.getPassword()
                )
        );

        String token = jwtService.generateToken(dto.getUsername());
        saveAuthLog(dto.getUsername(), token);

        return new AuthResponseDto(token);
    }
    private void saveAuthLog(String username, String token) {
        AuthLog authLog = new AuthLog();

        authLog.setUsername(username);
        authLog.setToken(token);

        authLog.setIssuedAt(
                LocalDateTime.ofInstant(
                        jwtService.extractIssuedAt(token).toInstant(),
                        ZoneId.systemDefault()
                )
        );

        authLog.setExpiresAt(
                LocalDateTime.ofInstant(
                        jwtService.extractExpiration(token).toInstant(),
                        ZoneId.systemDefault()
                )
        );

        authLogRepository.save(authLog);
    }
}