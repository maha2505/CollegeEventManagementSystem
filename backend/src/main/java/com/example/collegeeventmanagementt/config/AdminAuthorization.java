package com.example.collegeeventmanagementt.config;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class AdminAuthorization {

    private AdminAuthorization() {
    }

    public static void checkAdmin(HttpSession session) {

        Boolean loggedIn =
                (Boolean) session.getAttribute("ADMIN_LOGGED_IN");

        if (!Boolean.TRUE.equals(loggedIn)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Admin access required"
            );
        }
    }
}