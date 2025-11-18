package com.eventallinone.booking.repository;

import com.eventallinone.booking.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}
