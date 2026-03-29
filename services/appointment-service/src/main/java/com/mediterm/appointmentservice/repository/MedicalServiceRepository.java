package com.mediterm.appointmentservice.repository;

import com.mediterm.appointmentservice.entity.MedicalService;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicalServiceRepository extends JpaRepository<MedicalService, Long> {
}