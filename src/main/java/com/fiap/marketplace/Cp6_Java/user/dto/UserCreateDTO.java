package com.fiap.marketplace.Cp6_Java.user.dto;

import com.fiap.marketplace.Cp6_Java.user.enums.UserRole;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UserCreateDTO {
    private String name;
    private String email;
    private UserRole role;
}