package com.example.collegeeventmanagementt.repository;

import com.example.collegeeventmanagementt.entity.Registration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RegistrationRepository
        extends JpaRepository<Registration, Long> {

    Optional<Registration> findByRegistrationId(String registrationId);

    List<Registration> findByStatus(String status);

    List<Registration> findByStudentEmail(String studentEmail);

    boolean existsByStudentEmailAndEventId(
            String studentEmail,
            Long eventId
    );
}