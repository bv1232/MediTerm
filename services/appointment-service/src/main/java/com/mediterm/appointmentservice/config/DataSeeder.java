package com.mediterm.appointmentservice.config;

import com.mediterm.appointmentservice.entity.Appointment;
import com.mediterm.appointmentservice.entity.MedicalService;
import com.mediterm.appointmentservice.repository.AppointmentRepository;
import com.mediterm.appointmentservice.repository.MedicalServiceRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalTime;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedData(
            MedicalServiceRepository medicalServiceRepository,
            AppointmentRepository appointmentRepository) {
        return args -> {
            if (medicalServiceRepository.count() == 0) {
                medicalServiceRepository.save(MedicalService.builder()
                        .name("Opšti pregled")
                        .description("Standardni pregled kod doktora")
                        .durationMinutes(30)
                        .price(50.0)
                        .build());

                medicalServiceRepository.save(MedicalService.builder()
                        .name("Dermatološki pregled")
                        .description("Pregled kože i promjena na koži")
                        .durationMinutes(40)
                        .price(70.0)
                        .build());
            }

            if (appointmentRepository.count() == 0) {
                appointmentRepository.save(Appointment.builder()
                        .patientId(1L)
                        .doctorId(2L)
                        .serviceId(1L)
                        .appointmentDate(LocalDate.now().plusDays(1))
                        .startTime(LocalTime.of(10, 0))
                        .status("BOOKED")
                        .build());

                appointmentRepository.save(Appointment.builder()
                        .patientId(1L)
                        .doctorId(2L)
                        .serviceId(2L)
                        .appointmentDate(LocalDate.now().plusDays(2))
                        .startTime(LocalTime.of(12, 30))
                        .status("BOOKED")
                        .build());
            }
        };
    }
}