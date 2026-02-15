package com.management.hospital.dto;

import com.management.hospital.Enums.BloodGroupType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class BloodGroupByTypeRepoEntity {
    private BloodGroupType bloodGroup;
    private long count;
}
