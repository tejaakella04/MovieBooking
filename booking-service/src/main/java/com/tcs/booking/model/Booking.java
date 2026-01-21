package com.tcs.booking.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;       // reference to User
    private Long showtimeId;   // reference to Showtime
    private int numberOfSeats;
    private String bookingDate; // e.g. 2025-12-29
    private String status;      // e.g. CONFIRMED, CANCELLED

}
