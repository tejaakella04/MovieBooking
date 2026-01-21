package com.tcs.showtime.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tcs.showtime.model.Showtime;

public interface ShowtimeRepository extends JpaRepository<Showtime, Long> {
}
