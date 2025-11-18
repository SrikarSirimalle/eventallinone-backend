package com.eventallinone.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.eventallinone.booking.model.Event;

public interface EventRepository extends JpaRepository<Event, Long> {
}
