package mk.finki.ukim.emt.lab1.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import mk.finki.ukim.emt.lab1.model.enums.Role;

@Data
@AllArgsConstructor
public class UserResponseDto {
    private Long id;
    private String name;
    private String username;
    private Role role;
}