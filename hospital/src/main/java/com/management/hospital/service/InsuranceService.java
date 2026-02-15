package com.management.hospital.service;

import org.springframework.stereotype.Service;

import com.management.hospital.Entity.Insurance;
import com.management.hospital.Entity.Patient;
import com.management.hospital.repository.PatientRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InsuranceService {
    private final PatientRepository patientRepo;

    @Transactional
    public Patient assignedInsurancetoPatient(Insurance insurance, long patientId) {
        Patient p = patientRepo.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient not found with Id " + patientId));
        p.setInsurance(insurance);
        insurance.setPatient(p);
        return p;
    }

    @Transactional
    public void disAssociatePatientFromInsurance(Long patientId) {
        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Insurance insurance = patient.getInsurance();

        if (insurance != null) {
            patient.setInsurance(null);
            // insurance.setPatient(null); // break both sides
        }
    }

}
