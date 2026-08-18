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
@RequestMapping("/student")
@CrossOrigin(
    origins = "http://localhost:5173",
    allowCredentials = "true"
)
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // ================================
    // STUDENT REGISTER
    // ================================

    @PostMapping("/register")
    public ResponseEntity<?> registerStudent(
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

        if (studentRepository.existsByEmail(student.getEmail())) {

            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of(
                            "message",
                            "An account with this email already exists."
                    ));
        }

        Student savedStudent = studentRepository.save(student);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of(
                        "message",
                        "Student account created successfully.",
                        "studentId",
                        savedStudent.getId(),
                        "name",
                        savedStudent.getName(),
                        "email",
                        savedStudent.getEmail()
                ));
    }


    // ================================
    // STUDENT LOGIN
    // ================================

    @PostMapping("/login")
    public ResponseEntity<?> loginStudent(
            @RequestBody Map<String, String> loginData,
            HttpSession session) {

        String email = loginData.get("email");
        String password = loginData.get("password");

        if (email == null || email.trim().isEmpty()) {

            return ResponseEntity.badRequest()
                    .body(Map.of(
                            "message",
                            "Email is required."
                    ));
        }

        if (password == null || password.trim().isEmpty()) {

            return ResponseEntity.badRequest()
                    .body(Map.of(
                            "message",
                            "Password is required."
                    ));
        }

        Optional<Student> studentOptional =
                studentRepository.findByEmail(email);

        if (studentOptional.isEmpty()) {

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                            "message",
                            "Invalid email or password."
                    ));
        }

        Student student = studentOptional.get();

        if (!student.getPassword().equals(password)) {

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                            "message",
                            "Invalid email or password."
                    ));
        }

        // Store student information in session
        session.setAttribute("studentId", student.getId());
        session.setAttribute("studentName", student.getName());
        session.setAttribute("studentEmail", student.getEmail());

        return ResponseEntity.ok(
                Map.of(
                        "message", "Login successful.",
                        "studentId", student.getId(),
                        "name", student.getName(),
                        "email", student.getEmail()
                )
        );
    }


    // ================================
    // CURRENT STUDENT
    // ================================

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentStudent(
            HttpSession session) {

        Object studentId =
                session.getAttribute("studentId");

        if (studentId == null) {

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                            "message",
                            "Student is not logged in."
                    ));
        }

        return ResponseEntity.ok(
                Map.of(
                        "studentId",
                        session.getAttribute("studentId"),

                        "name",
                        session.getAttribute("studentName"),

                        "email",
                        session.getAttribute("studentEmail")
                )
        );
    }


    // ================================
    // STUDENT LOGOUT
    // ================================

    @PostMapping("/logout")
    public ResponseEntity<?> logoutStudent(
            HttpSession session) {

        session.invalidate();

        return ResponseEntity.ok(
                Map.of(
                        "message",
                        "Logged out successfully."
                )
        );
    }
}