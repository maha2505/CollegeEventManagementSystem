package com.example.collegeeventmanagementt.service;

import com.example.collegeeventmanagementt.entity.Registration;
import com.example.collegeeventmanagementt.repository.RegistrationRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RegistrationService {

    private final RegistrationRepository registrationRepository;

    public RegistrationService(
            RegistrationRepository registrationRepository) {

        this.registrationRepository = registrationRepository;
    }

    public Registration registerStudent(
            String studentName,
            String studentEmail,
            String studentPhone,
            Long eventId,
            String eventName) {

        if (registrationRepository
                .existsByStudentEmailAndEventId(studentEmail, eventId)) {

            throw new RuntimeException(
                    "Student has already registered for this event."
            );
        }

        String registrationId =
                "REG-" +
                UUID.randomUUID()
                        .toString()
                        .substring(0, 8)
                        .toUpperCase();

        Registration registration =
                new Registration(
                        registrationId,
                        studentName,
                        studentEmail,
                        studentPhone,
                        eventId,
                        eventName,
                        "PENDING"
                );

        return registrationRepository.save(registration);
    }

    public List<Registration> getAllRegistrations() {
        return registrationRepository.findAll();
    }

    public Registration getByRegistrationId(
            String registrationId) {

        return registrationRepository
                .findByRegistrationId(registrationId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Registration not found"
                        ));
    }

    public Registration updateStatus(
            String registrationId,
            String status) {

        Registration registration =
                getByRegistrationId(registrationId);

        registration.setStatus(status);

        return registrationRepository.save(registration);
    }

    public List<Registration> getStudentRegistrations(
            String email) {

        return registrationRepository
                .findByStudentEmail(email);
    }
}