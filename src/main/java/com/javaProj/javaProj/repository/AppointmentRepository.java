package com.javaProj.javaProj.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.javaProj.javaProj.entity.AppointmentEntity;

public interface AppointmentRepository extends JpaRepository<AppointmentEntity,Long> {
    
}
