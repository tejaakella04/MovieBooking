// src/main/java/com/tcs/gateway/feign/BookingClient.java
package com.tcs.gateway.feign;

import com.tcs.gateway.model.Booking;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "booking-service", url = "http://localhost:8085/bookings")
public interface BookingClient {
    @GetMapping
    List<Booking> getAllBookings();

    @GetMapping("/{id}")
    Booking getBookingById(@PathVariable Long id);

    @PostMapping
    Booking addBooking(@RequestBody Booking booking);

    @PutMapping("/{id}")
    Booking updateBooking(@PathVariable Long id, @RequestBody Booking booking);

    @DeleteMapping("/{id}")
    String deleteBooking(@PathVariable Long id);
}
