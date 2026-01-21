// src/main/java/com/tcs/gateway/model/Payment.java
package com.tcs.gateway.model;

import lombok.Data;

@Data
public class Payment {
    private Long id;
    private Long bookingId;
    private String paymentDate;
    private double amount;
    private String paymentMethod;
    private String status;

}
