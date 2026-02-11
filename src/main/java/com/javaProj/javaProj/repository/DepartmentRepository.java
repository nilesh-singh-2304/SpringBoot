package com.javaProj.javaProj.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.javaProj.javaProj.entity.DepartmentEntity;

public interface DepartmentRepository extends JpaRepository<DepartmentEntity,Long> {

}
