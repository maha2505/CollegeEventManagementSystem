package com.example.collegeeventmanagementt.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.collegeeventmanagementt.entity.EventRegistration;

public interface EventRegistrationRepository
        extends JpaRepository<EventRegistration, Long> {

    Optional<EventRegistration> findByRegistrationId(
            String registrationId
    );

    List<EventRegistration> findAllByOrderByRegisteredAtDesc();

    boolean existsByEventIdAndStudentEmail(
            Long eventId,
            String studentEmail
    );
}