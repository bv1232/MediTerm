package com.mediterm.clinicalservice.config;

import com.mediterm.clinicalservice.entity.MedicalRecord;
import com.mediterm.clinicalservice.entity.Notification;
import com.mediterm.clinicalservice.repository.MedicalRecordRepository;
import com.mediterm.clinicalservice.repository.NotificationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedData(
            MedicalRecordRepository medicalRecordRepository,
            NotificationRepository notificationRepository) {
        return args -> {
            if (medicalRecordRepository.count() == 0) {
                medicalRecordRepository.save(MedicalRecord.builder()
                        .appointmentId(1L)
                        .patientId(1L)
                        .doctorId(2L)
                        .diagnosis("Pacijent ima blagu upalu grla. Preporučena terapija i mirovanje.")
                        .createdAt(LocalDateTime.now())
                        .build());

                medicalRecordRepository.save(MedicalRecord.builder()
                        .appointmentId(2L)
                        .patientId(1L)
                        .doctorId(2L)
                        .diagnosis("Dermatološki pregled pokazao blagu iritaciju kože.")
                        .createdAt(LocalDateTime.now())
                        .build());
            }

            if (notificationRepository.count() == 0) {
                notificationRepository.save(Notification.builder()
                        .userId(1L)
                        .type("EMAIL")
                        .message("Vaš medicinski nalaz je evidentiran.")
                        .sentAt(LocalDateTime.now())
                        .status("SENT")
                        .build());

                notificationRepository.save(Notification.builder()
                        .userId(1L)
                        .type("SMS")
                        .message("Podsjetnik: pregled je zakazan za sutra.")
                        .sentAt(LocalDateTime.now())
                        .status("SENT")
                        .build());
            }
        };
    }
}