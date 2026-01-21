package com.tcs.showtime.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Showtime {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long movieId;     // reference to Movie
    private Long theatreId;   // reference to Theatre
    private String showDate;  // e.g. 2025-12-29
    private String showTime;  // e.g. 18:30
    private int availableSeats;

    
}
