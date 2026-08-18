package com.example.collegeeventmanagementt.controller;

import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.collegeeventmanagementt.config.AdminAuthorization;
import com.example.collegeeventmanagementt.entity.Event;
import com.example.collegeeventmanagementt.service.EventService;

@RestController
@CrossOrigin(
    origins = "http://localhost:5173",
    allowCredentials = "true"
)
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    // PUBLIC - anyone can view events
    @GetMapping("/events")
    public List<Event> getEvents() {
        return eventService.getAllEvents();
    }

    // ADMIN ONLY
    @PostMapping("/admin/events")
    public Event createEvent(
            @RequestBody Event event,
            HttpSession session) {

        AdminAuthorization.checkAdmin(session);

        return eventService.saveEvent(event);
    }

    // ADMIN ONLY
    @PutMapping("/admin/events/{id}")
    public Event updateEvent(
            @PathVariable Long id,
            @RequestBody Event event,
            HttpSession session) {

        AdminAuthorization.checkAdmin(session);

        return eventService.updateEvent(id, event);
    }

    // ADMIN ONLY
    @DeleteMapping("/admin/events/{id}")
    public ResponseEntity<?> deleteEvent(
            @PathVariable Long id,
            HttpSession session) {

        AdminAuthorization.checkAdmin(session);

        eventService.deleteEvent(id);

        return ResponseEntity.ok(
            new MessageResponse("Event deleted successfully")
        );
    }

    public record MessageResponse(String message) {}
}