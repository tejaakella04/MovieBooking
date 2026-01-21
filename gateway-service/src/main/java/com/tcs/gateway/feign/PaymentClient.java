// src/main/java/com/tcs/gateway/feign/PaymentClient.java
package com.tcs.gateway.feign;

import com.tcs.gateway.model.Payment;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "payment-service", url = "http://localhost:8086/payments")
public interface PaymentClient {
    @GetMapping
    List<Payment> getAllPayments();

    @GetMapping("/{id}")
    Payment getPaymentById(@PathVariable Long id);

    @PostMapping
    Payment addPayment(@RequestBody Payment payment);

    @PutMapping("/{id}")
    Payment updatePayment(@PathVariable Long id, @RequestBody Payment payment);

    @DeleteMapping("/{id}")
    String deletePayment(@PathVariable Long id);
}
