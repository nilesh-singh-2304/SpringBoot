package com.javaProj.javaProj.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.javaProj.javaProj.entity.DoctorEntity;

public interface DoctorRepository extends JpaRepository<DoctorEntity,Long> {

}
