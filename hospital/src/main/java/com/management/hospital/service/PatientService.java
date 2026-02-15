package com.management.hospital.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.management.hospital.Entity.Patient;
import com.management.hospital.dto.PatientResponseDto;
import com.management.hospital.repository.PatientRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public PatientResponseDto getPatientById(Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient Not " +
                        "Found with id: " + patientId));
        return modelMapper.map(patient, PatientResponseDto.class);
    }

    public List<PatientResponseDto> getAllPatients(Integer pageNumber, Integer pageSize) {

    var page = patientRepository.findAll(PageRequest.of(pageNumber, pageSize));

    System.out.println("TOTAL ELEMENTS = " + page.getTotalElements());

    return page.getContent()
            .stream()
            .map(patient -> modelMapper.map(patient, PatientResponseDto.class))
            .toList();
}

}
