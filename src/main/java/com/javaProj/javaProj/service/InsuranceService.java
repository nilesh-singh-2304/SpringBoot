package com.javaProj.javaProj.service;

import org.springframework.stereotype.Service;

import com.javaProj.javaProj.entity.InsuranceEntity;
import com.javaProj.javaProj.entity.PatientEntity;
import com.javaProj.javaProj.repository.InsuranceRepository;
import com.javaProj.javaProj.repository.PatientRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public PatientEntity assigInsuranceToPatient(InsuranceEntity insuranceEntity , Long patientId){
        PatientEntity patient = patientRepository.findById(patientId).orElseThrow(() -> new EntityNotFoundException("Patient with Id not found"));
        patient.setInsurance(insuranceEntity); // yha hmne patient ko dirty kr dia hh and yha transactional bhi lga hua h 
        //age transactinal nhi lga hota toh yeh changes bs persistence context m rhte and db m nhi jate , but yha lga hua hh toh db m bhi chnges ho jyenge
        //age insurance phle se nhi bna hua h toh phle yeh line insurance ko bna kr db m save kr degi fr uski id yha attach bhi kr degi
        insuranceEntity.setPatient(patient);   //just written to maintain bidirectional consistency

        return patient;
    }

    @Transactional
    public PatientEntity removeInsuranceFromPatient(Long patientId){
        PatientEntity patient = patientRepository.findById(patientId).orElseThrow(() -> new EntityNotFoundException("Patient with Id not found"));
        patient.setInsurance(null);
        return patient;
    }
}
