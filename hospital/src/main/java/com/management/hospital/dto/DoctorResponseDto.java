package com.management.hospital.dto;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorResponseDto {
private Long id;
    private String name;
    private String specialization;
    private String email;
}
