package com.javaProj.javaProj.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.javaProj.javaProj.entity.InsuranceEntity;

public interface InsuranceRepository extends JpaRepository<InsuranceEntity,Long> {

}
