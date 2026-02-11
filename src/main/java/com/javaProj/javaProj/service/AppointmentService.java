package com.javaProj.javaProj.service;

import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import com.javaProj.javaProj.entity.AppointmentEntity;
import com.javaProj.javaProj.entity.DoctorEntity;
import com.javaProj.javaProj.entity.PatientEntity;
import com.javaProj.javaProj.repository.AppointmentRepository;
import com.javaProj.javaProj.repository.DoctorRepository;
import com.javaProj.javaProj.repository.PatientRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public AppointmentEntity createAppointment(AppointmentEntity appointment , Long doctorId , Long patientId){
        DoctorEntity doctor = doctorRepository.findById(doctorId).orElseThrow(() -> new EntityNotFoundException("Doctor with Id not found"));
        PatientEntity patient = patientRepository.findById(patientId).orElseThrow(() -> new EntityNotFoundException("Patient with Id not found"));
        if(appointment.getId() != null) throw new IllegalArgumentException("Appointment creation failed");
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);

        patient.getAppointments().add(appointment); //updating the patient side bhi krna pdega , kyuki hmne bidirectional mapping kiya h

        return appointmentRepository.save(appointment);
    }

    @PreAuthorize("hasRole('ADMIN') OR (hasRole('DOCTOR') AND patientId = authentication.principal.id) ")   //to implement method level security
    //can also write like : #doctorId == authentication.principal.id
    @Transactional
    @Secured("ROLE_PATIENT")   //only roles can be defined
    public AppointmentEntity reassignAppointmentToDoctor(Long appointmentId , Long doctorId){
        AppointmentEntity appointment = appointmentRepository.findById(appointmentId).orElseThrow(() -> new EntityNotFoundException("Appointment with Id not found"));
        DoctorEntity doctor = doctorRepository.findById(doctorId).orElseThrow(() -> new EntityNotFoundException("Doctor with Id not found"));

        appointment.setDoctor(doctor); //yha biderectional ki need nhi h kyuki doctor entity m appointment ka koi reference nhi h , but patient entity m appointment ka reference h isliye patient entity m update krna pdega
        return appointment; //we dont need to explicitly save the appointment because of transactional annotation, it will be automatically saved at the end of the transaction if there are any changes to the appointment entity
        // return appointmentRepository.save(appointment);
    }


}
