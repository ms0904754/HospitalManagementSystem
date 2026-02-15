package com.management.hospital.dto;

import java.util.*;
import com.management.hospital.Entity.type.RoleType;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignUpRequestDto {
    private String username;
    private String password;
    private String name;

    private Set<RoleType> roles = new HashSet<>();
}
