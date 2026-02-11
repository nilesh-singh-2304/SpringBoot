package com.javaProj.javaProj;

import static org.mockito.ArgumentMatchers.any;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.javaProj.javaProj.entity.AppointmentEntity;
import com.javaProj.javaProj.entity.InsuranceEntity;
import com.javaProj.javaProj.entity.PatientEntity;
import com.javaProj.javaProj.repository.InsuranceRepository;
import com.javaProj.javaProj.service.AppointmentService;
import com.javaProj.javaProj.service.InsuranceService;


@SpringBootTest
public class InsuranceTest {

    // @Autowired
    // private InsuranceService insuranceService;

    // @Autowired
    // private AppointmentService appointmentService;

    // @Test
    // public void testInsurance() {
    //     // Test code for insurance functionality
    //     // InsuranceEntity insurance = InsuranceEntity.builder()
    //     // .policyNumber("HDFC_12345678")
    //     // .provider("HDFC")
    //     // .validUntil(java.time.LocalDate.of(2023, 12, 31))
    //     // .build();

    //     // PatientEntity patient = insuranceService.assigInsuranceToPatient(insurance, 5L);
    //     // System.out.println("Assigned Insurance to Patient: " + patient);


    //     //disassociating the insurance from the patient
    //     PatientEntity newPatient = insuranceService.removeInsuranceFromPatient(5L);
    //     System.out.println("Disassociated Insurance from Patient: " + newPatient);
    // }

    // @Test
    // public void testAppointment() {
    //     AppointmentEntity appointment = AppointmentEntity.builder()
    //     .appointmetTime(LocalDateTime.of(2025, 3, 15, 14, 30))
    //     .reason("Cancer")
    //     .build();

    //     AppointmentEntity newAppointment = appointmentService.createAppointment(appointment, 1L, 3L);
    //     System.out.println("Created Appointment: " + newAppointment);

    //     AppointmentEntity updatedAppointment = appointmentService.reassignAppointmentToDoctor(newAppointment.getId(), 2L);
    //     System.out.println("Reassigned Appointment to Doctor: " + updatedAppointment);
    // }
}
