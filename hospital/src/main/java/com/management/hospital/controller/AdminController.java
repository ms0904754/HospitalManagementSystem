package com.management.hospital.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.management.hospital.dto.PatientResponseDto;
import com.management.hospital.service.DoctorService;
import com.management.hospital.service.PatientService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j 
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {
     private final PatientService patientService;
    private final DoctorService doctorService;

    @GetMapping("/patients")
    public ResponseEntity<List<PatientResponseDto>> getAllPatients(
            @RequestParam(value = "page", defaultValue = "0") Integer pageNumber,
            @RequestParam(value = "size", defaultValue = "5") Integer pageSize
    ) {
         log.info("AdminController: getAllPatients called with page={}, size={}", pageNumber, pageSize);
        return ResponseEntity.ok(patientService.getAllPatients(pageNumber, pageSize));
    }

    // @PostMapping("/onBoardNewDoctor")
    // public ResponseEntity<DoctorResponseDto> onBoardNewDoctor(@RequestBody OnboardDoctorRequestDto onboardDoctorRequestDto) {
    //     return ResponseEntity.status(HttpStatus.CREATED).body(doctorService.onBoardNewDoctor(onboardDoctorRequestDto));
    // }

}
