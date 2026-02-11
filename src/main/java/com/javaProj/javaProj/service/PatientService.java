package com.javaProj.javaProj.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.javaProj.javaProj.entity.PatientEntity;
import com.javaProj.javaProj.repository.PatientRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    public List<PatientEntity> getPatient(){
        return patientRepository.findAll();
    }

    public PatientEntity addPatient(PatientEntity patientEntity){
        return patientRepository.save(patientEntity);
    }

    @Transactional    //uses persistence i.e. l1 caching , saare changes auto commit ho jyenge in db
    public PatientEntity getPatientById(Long id){
        return patientRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Patient with id not found"));
    }
}
