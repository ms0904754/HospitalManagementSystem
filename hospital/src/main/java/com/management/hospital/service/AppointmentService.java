package com.management.hospital.service;

import org.springframework.stereotype.Service;

import com.management.hospital.Entity.Appointment;
import com.management.hospital.Entity.Doctor;
import com.management.hospital.Entity.Patient;
import com.management.hospital.repository.AppointmentRepository;
import com.management.hospital.repository.DoctorRepository;
import com.management.hospital.repository.PatientRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final DoctorRepository doctorRepo;
    private final AppointmentRepository appointmentRepo;
    private final PatientRepository patientRepo;

    @Transactional
    public Appointment createNewAppointment(Appointment appointment, long doctorId, long patientId) {
        Doctor doctor = doctorRepo.findById(doctorId).orElseThrow(() -> new RuntimeException("Patient not found with id: " + doctorId));
        Patient patient = patientRepo.findById(patientId).orElseThrow(() -> new RuntimeException("Patient not found with id: " + patientId));
        // if (appointment.getId() == 0)
        //     throw new IllegalArgumentException("Appointment should not have id before");
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        patient.getAppointments().add(appointment); // just to maintain bi-directional mapping
        return appointmentRepo.save(appointment);
    }
    @Transactional
    public Appointment reAssignAppointmentToAnotherDoctor(Long appointmentId, Long doctorId) {
        Appointment appointment = appointmentRepo.findById(appointmentId).orElseThrow();
        Doctor doctor = doctorRepo.findById(doctorId).orElseThrow();
        appointment.setDoctor(doctor);
        doctor.getAppointments().add(appointment);
        return appointment;
    }

}
