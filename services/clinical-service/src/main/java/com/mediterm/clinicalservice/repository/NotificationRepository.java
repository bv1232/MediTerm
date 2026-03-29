package com.mediterm.clinicalservice.repository;

import com.mediterm.clinicalservice.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}