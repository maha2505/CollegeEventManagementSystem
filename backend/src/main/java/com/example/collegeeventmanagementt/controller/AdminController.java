package com.example.collegeeventmanagementt.controller;
import com.example.collegeeventmanagementt.entity.Registration;
import com.example.collegeeventmanagementt.service.RegistrationService;

import java.util.List;
import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@CrossOrigin(
    origins = "http://localhost:5173",
    allowCredentials = "true"
)
public class AdminController {

    @Value("${admin.username}")
    private String adminUsername;

    @Value("${admin.password}")
    private String adminPassword;

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody AdminLoginRequest request,
            HttpSession session) {

        if (adminUsername.equals(request.username())
                && adminPassword.equals(request.password())) {

            session.setAttribute("ADMIN_LOGGED_IN", true);

            return ResponseEntity.ok(
                new MessageResponse("Admin login successful")
            );
        }

        return ResponseEntity.status(401)
                .body(new MessageResponse("Invalid username or password"));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpSession session) {

        session.invalidate();

        return ResponseEntity.ok(
            new MessageResponse("Admin logged out successfully")
        );
    }

    @GetMapping("/check")
    public ResponseEntity<?> checkAdmin(HttpSession session) {

        Boolean loggedIn =
                (Boolean) session.getAttribute("ADMIN_LOGGED_IN");

        if (Boolean.TRUE.equals(loggedIn)) {
            return ResponseEntity.ok(
                new MessageResponse("Admin authenticated")
            );
        }

        return ResponseEntity.status(401)
                .body(new MessageResponse("Not authenticated"));
    }

    public record AdminLoginRequest(
            String username,
            String password
    ) {}

    public record MessageResponse(
            String message
    ) {}
    private final RegistrationService registrationService;

    public AdminController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }
    @GetMapping("/registrations")
    public ResponseEntity<?> getAllRegistrations(HttpSession session) {

        Boolean loggedIn =
                (Boolean) session.getAttribute("ADMIN_LOGGED_IN");

        if (!Boolean.TRUE.equals(loggedIn)) {
            return ResponseEntity.status(401)
                    .body(new MessageResponse("Not authenticated"));
        }

        List<Registration> registrations =
                registrationService.getAllRegistrations();

        return ResponseEntity.ok(registrations);
    }
}