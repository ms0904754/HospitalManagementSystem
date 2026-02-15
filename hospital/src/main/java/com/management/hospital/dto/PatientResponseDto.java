package com.management.hospital.dto;

import java.time.LocalDate;

import com.management.hospital.Enums.BloodGroupType;

import lombok.Data;

@Data
public class PatientResponseDto {
    private Long id;
    private String name;
    private String gender;
    private LocalDate birthDate;
    private BloodGroupType bloodGroup;
}
