package com.eventallinone.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.eventallinone.booking.entity.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
}
