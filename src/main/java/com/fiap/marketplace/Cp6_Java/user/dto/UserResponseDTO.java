package com.fiap.marketplace.Cp6_Java.user.dto;

import com.fiap.marketplace.Cp6_Java.user.enums.UserRole;
import com.fiap.marketplace.Cp6_Java.user.models.User;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UserResponseDTO {

    private Long id;
    private String name;
    private String email;
    private UserRole role;

    public UserResponseDTO(User user) {
        this.id = user.getId();
        this.name = user.getName();
        this.email = user.getEmail();
        this.role = user.getRole();
    }
}