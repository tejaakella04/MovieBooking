package com.tcs.payment.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long bookingId;    // reference to Booking
    private String paymentDate;
    private double amount;
    private String paymentMethod; // e.g. CARD, UPI, NETBANKING
    private String status;        // e.g. SUCCESS, FAILED

    
}
