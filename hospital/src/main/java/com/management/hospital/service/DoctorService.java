package com.management.hospital.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.management.hospital.Entity.Doctor;
import com.management.hospital.dto.DoctorResponseDto;
import com.management.hospital.repository.DoctorRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class DoctorService {
    private final DoctorRepository doctorRepository;
    // private final UserRepository userRepository;

    public List<DoctorResponseDto> getAllDoctors() {
        List<Doctor> doctorlist = doctorRepository.findAll();
        List<DoctorResponseDto> doctorResponseList = doctorlist.stream()
                .map(doctor -> {
                    DoctorResponseDto dto = new DoctorResponseDto();
                    BeanUtils.copyProperties(doctor, dto);
                    return dto;
                })
                .collect(Collectors.toList());
        return doctorResponseList;
    }

    // @Transactional
    // public DoctorResponseDto onBoardNewDoctor(OnboardDoctorRequestDto onBoardDoctorRequestDto) {
    //     User user = userRepository.findById(onBoardDoctorRequestDto.getUserId()).orElseThrow();

    //     if (doctorRepository.existsById(onBoardDoctorRequestDto.getUserId())) {
    //         throw new IllegalArgumentException("Already a doctor");
    //     }

    //     Doctor doctor = Doctor.builder()
    //             .name(onBoardDoctorRequestDto.getName())
    //             .specialization(onBoardDoctorRequestDto.getSpecialization())
    //             .user(user)
    //             .build();

    //     user.getRoles().add(RoleType.DOCTOR);

    //     return modelMapper.map(doctorRepository.save(doctor), DoctorResponseDto.class);
    // }
}
