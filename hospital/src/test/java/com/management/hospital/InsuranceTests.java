package com.management.hospital;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.management.hospital.Entity.Appointment;
import com.management.hospital.Entity.Insurance;
import com.management.hospital.service.AppointmentService;
import com.management.hospital.service.InsuranceService;
// import com.management.hospital.service.InsuranceService;

@SpringBootTest
public class InsuranceTests {

    @Autowired
    private InsuranceService insuranceservie;

    @Autowired
    private AppointmentService appointmentservice;



    @Test
    public void testInsurance()
    {
        Insurance insurance = Insurance.builder().policyNumber("sbi_1234").provider("sbi").validUntil(LocalDate.of(2028,10, 20)).build();
        Insurance insurance2 = Insurance.builder().policyNumber("hdfc_1234").provider("hdfc").validUntil(LocalDate.of(2026,10, 20)).build();
        insuranceservie.assignedInsurancetoPatient(insurance,3L);
        insuranceservie.assignedInsurancetoPatient(insurance2,1L);
    }
    @Test
    public void testdisassociatePatientfromInsurance()
    {
        insuranceservie.disAssociatePatientFromInsurance(3L);
    }

    @Test
    public void testNewAppointment()
    {
        Appointment appointment = Appointment.builder().appointmentTime(LocalDateTime.of(2026, 06, 15, 9, 00,00)).reason("Heart Problem").build();
        Appointment newAppointment = appointmentservice.createNewAppointment(appointment, 1L, 2L);
        appointmentservice.reAssignAppointmentToAnotherDoctor(appointment.getId(), 2L);
    }
}
