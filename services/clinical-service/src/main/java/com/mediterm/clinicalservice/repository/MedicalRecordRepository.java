package com.mediterm.clinicalservice.repository;

import com.mediterm.clinicalservice.entity.MedicalRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {
}