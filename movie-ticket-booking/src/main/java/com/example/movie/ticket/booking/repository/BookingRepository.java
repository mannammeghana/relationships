
package com.example.movie.ticket.booking.repository;

import com.example.movie.ticket.booking.model.Booking;
import com.example.movie.ticket.booking.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByCustomer(Customer customer);
}
