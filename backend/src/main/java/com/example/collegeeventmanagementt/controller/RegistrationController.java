package com.example.collegeeventmanagementt.controller;

import com.example.collegeeventmanagementt.entity.Registration;
import com.example.collegeeventmanagementt.service.RegistrationService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/registrations")
@CrossOrigin(
        origins = "http://localhost:5173",
        allowCredentials = "true"
)
public class RegistrationController {

    private final RegistrationService registrationService;

    public RegistrationController(
            RegistrationService registrationService) {

        this.registrationService = registrationService;
    }

    @PostMapping
    public ResponseEntity<?> register(
            @RequestBody RegistrationRequest request) {

        try {

            Registration registration =
                    registrationService.registerStudent(
                            request.studentName(),
                            request.studentEmail(),
                            request.studentPhone(),
                            request.eventId(),
                            request.eventName()
                    );

            return ResponseEntity.ok(registration);

        } catch (RuntimeException e) {

            return ResponseEntity
                    .badRequest()
                    .body(new MessageResponse(e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<List<Registration>>
    getAllRegistrations() {

        return ResponseEntity.ok(
                registrationService.getAllRegistrations()
        );
    }

    @GetMapping("/{registrationId}")
    public ResponseEntity<?> getRegistration(
            @PathVariable String registrationId) {

        try {

            return ResponseEntity.ok(
                    registrationService
                            .getByRegistrationId(registrationId)
            );

        } catch (RuntimeException e) {

            return ResponseEntity
                    .notFound()
                    .build();
        }
    }
    @GetMapping("/admin/all")
    public ResponseEntity<List<Registration>> getAllAdminRegistrations() {

        return ResponseEntity.ok(
                registrationService.getAllRegistrations()
        );
    }

    @PutMapping("/{registrationId}/accept")
    public ResponseEntity<?> acceptRegistration(
            @PathVariable String registrationId) {

        try {

            Registration registration =
                    registrationService.updateStatus(
                            registrationId,
                            "ACCEPTED"
                    );

            return ResponseEntity.ok(registration);

        } catch (RuntimeException e) {

            return ResponseEntity
                    .notFound()
                    .build();
        }
    }

    @PutMapping("/{registrationId}/reject")
    public ResponseEntity<?> rejectRegistration(
            @PathVariable String registrationId) {

        try {

            Registration registration =
                    registrationService.updateStatus(
                            registrationId,
                            "REJECTED"
                    );

            return ResponseEntity.ok(registration);

        } catch (RuntimeException e) {

            return ResponseEntity
                    .notFound()
                    .build();
        }
    }

    @GetMapping("/student/{email}")
    public ResponseEntity<List<Registration>>
    getStudentRegistrations(
            @PathVariable String email) {

        return ResponseEntity.ok(
                registrationService
                        .getStudentRegistrations(email)
        );
    }

    public record RegistrationRequest(
            String studentName,
            String studentEmail,
            String studentPhone,
            Long eventId,
            String eventName
    ) {}

    public record MessageResponse(
            String message
    ) {}
    @PutMapping("/admin/{registrationId}/status")
    public ResponseEntity<?> updateRegistrationStatus(
            @PathVariable String registrationId,
            @RequestBody StatusRequest request) {

        try {

            Registration registration =
                    registrationService.updateStatus(
                            registrationId,
                            request.status()
                    );

            return ResponseEntity.ok(registration);

        } catch (RuntimeException e) {

            return ResponseEntity
                    .notFound()
                    .build();
        }
    }
    public record StatusRequest(
            String status
    ) {}
    private String generateRegistrationId() {

        return "REG-" +
               System.currentTimeMillis();
    }
    
}