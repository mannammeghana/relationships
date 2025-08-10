
package com.example.movie.ticket.booking.repository;

import com.example.movie.ticket.booking.model.Theater;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TheaterRepository extends JpaRepository<Theater, Long> { }
