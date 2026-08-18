package com.example.collegeeventmanagementt.controller;

import java.util.Map;
import java.util.Optional;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.collegeeventmanagementt.entity.Student;
import com.example.collegeeventmanagementt.repository.StudentRepository;

@RestController
@RequestMapping("/auth")
@CrossOrigin(
    origins = "http://localhost:5173",
    allowCredentials = "true"
)
public class AuthController {

    private final StudentRepository studentRepository;

    public AuthController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // ==========================
    // STUDENT REGISTER
    // ==========================

    @PostMapping("/register")
    public ResponseEntity<?> register(
            @RequestBody Student student) {

        if (student.getName() == null ||
            student.getName().trim().isEmpty()) {

            return ResponseEntity.badRequest()
                    .body(Map.of(
                        "message",
                        "Name is required."
                    ));
        }

        if (student.getEmail() == null ||
            student.getEmail().trim().isEmpty()) {

            return ResponseEntity.badRequest()
                    .body(Map.of(
                        "message",
                        "Email is required."
                    ));
        }

        if (student.getPassword() == null ||
            student.getPassword().trim().isEmpty()) {

            return ResponseEntity.badRequest()
                    .body(Map.of(
                        "message",
                        "Password is required."
                    ));
        }

        if (studentRepository.existsByEmail(
                student.getEmail())) {

            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(Map.of(
                        "message",
                        "An account with this email already exists."
                    ));
        }

        Student savedStudent =
                studentRepository.save(student);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of(
                    "message",
                    "Account created successfully!",
                    "id",
                    savedStudent.getId(),
                    "name",
                    savedStudent.getName(),
                    "email",
                    savedStudent.getEmail()
                ));
    }


    // ==========================
    // STUDENT LOGIN
    // ==========================

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody Map<String, String> data,
            HttpSession session) {

        String email = data.get("email");
        String password = data.get("password");

        Optional<Student> student =
                studentRepository.findByEmail(email);

        if (student.isEmpty()) {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                        "message",
                        "Invalid email or password."
                    ));
        }

        Student existingStudent = student.get();

        if (!existingStudent.getPassword()
                .equals(password)) {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                        "message",
                        "Invalid email or password."
                    ));
        }

        session.setAttribute(
                "studentId",
                existingStudent.getId()
        );

        session.setAttribute(
                "studentName",
                existingStudent.getName()
        );

        session.setAttribute(
                "studentEmail",
                existingStudent.getEmail()
        );

        return ResponseEntity.ok(
                Map.of(
                    "message",
                    "Login successful.",
                    "studentId",
                    existingStudent.getId(),
                    "name",
                    existingStudent.getName(),
                    "email",
                    existingStudent.getEmail()
                )
        );
    }
}