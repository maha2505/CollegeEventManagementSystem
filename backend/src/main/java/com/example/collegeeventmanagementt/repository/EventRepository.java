package com.example.collegeeventmanagementt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.collegeeventmanagementt.entity.Event;

public interface EventRepository extends JpaRepository<Event, Long> {

}