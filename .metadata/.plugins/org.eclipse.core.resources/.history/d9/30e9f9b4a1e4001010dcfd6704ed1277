// src/main/java/com/tcs/gateway/controller/GatewayController.java
package com.tcs.gateway.controller;

import com.tcs.gateway.feign.*;
import com.tcs.gateway.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class GatewayController {

    @Autowired private UserClient userClient;
    @Autowired private MovieClient movieClient;
    @Autowired private TheatreClient theatreClient;
    @Autowired private ShowtimeClient showtimeClient;
    @Autowired private BookingClient bookingClient;
    @Autowired private PaymentClient paymentClient;

    // Users
    @PostMapping("/users/register")
    public User register(@RequestBody User user) {
        return userClient.register(user);
    }

    @PostMapping("/users/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        return userClient.login(username, password);
    }

    // Movies
    @GetMapping("/movies")
    public List<Movie> getMovies() {
        return movieClient.getAllMovies();
    }

    @GetMapping("/movies/{id}")
    public Movie getMovie(@PathVariable Long id) {
        return movieClient.getMovieById(id);
    }

    @PostMapping("/movies")
    public Movie addMovie(@RequestBody Movie movie) {
        return movieClient.addMovie(movie);
    }

    @PutMapping("/movies/{id}")
    public Movie updateMovie(@PathVariable Long id, @RequestBody Movie movie) {
        return movieClient.updateMovie(id, movie);
    }

    @DeleteMapping("/movies/{id}")
    public String deleteMovie(@PathVariable Long id) {
        return movieClient.deleteMovie(id);
    }

    // Theatres
    @GetMapping("/theatres")
    public List<Theatre> getTheatres() {
        return theatreClient.getAllTheatres();
    }

    @GetMapping("/theatres/{id}")
    public Theatre getTheatre(@PathVariable Long id) {
        return theatreClient.getTheatreById(id);
    }

    @PostMapping("/theatres")
    public Theatre addTheatre(@RequestBody Theatre theatre) {
        return theatreClient.addTheatre(theatre);
    }

    @PutMapping("/theatres/{id}")
    public Theatre updateTheatre(@PathVariable Long id, @RequestBody Theatre theatre) {
        return theatreClient.updateTheatre(id, theatre);
    }

    @DeleteMapping("/theatres/{id}")
    public String deleteTheatre(@PathVariable Long id) {
        return theatreClient.deleteTheatre(id);
    }

    // Showtimes
    @GetMapping("/showtimes")
    public List<Showtime> getShowtimes() {
        return showtimeClient.getAllShowtimes();
    }

    @GetMapping("/showtimes/{id}")
    public Showtime getShowtime(@PathVariable Long id) {
        return showtimeClient.getShowtimeById(id);
    }

    @PostMapping("/showtimes")
    public Showtime addShowtime(@RequestBody Showtime showtime) {
        return showtimeClient.addShowtime(showtime);
    }

    @PutMapping("/showtimes/{id}")
    public Showtime updateShowtime(@PathVariable Long id, @RequestBody Showtime showtime) {
        return showtimeClient.updateShowtime(id, showtime);
    }

    @DeleteMapping("/showtimes/{id}")
    public String deleteShowtime(@PathVariable Long id) {
        return showtimeClient.deleteShowtime(id);
    }

    // Bookings
    @GetMapping("/bookings")
    public List<Booking> getBookings() {
        return bookingClient.getAllBookings();
    }

    @GetMapping("/bookings/{id}")
    public Booking getBooking(@PathVariable Long id) {
        return bookingClient.getBookingById(id);
    }

    @PostMapping("/bookings")
    public Booking addBooking(@RequestBody Booking booking) {
        return bookingClient.addBooking(booking);
    }

    @PutMapping("/bookings/{id}")
    public Booking updateBooking(@PathVariable Long id, @RequestBody Booking booking) {
        return bookingClient.updateBooking(id, booking);
    }

    @DeleteMapping("/bookings/{id}")
    public String deleteBooking(@PathVariable Long id) {
        return bookingClient.deleteBooking(id);
    }

    // Payments
    @GetMapping("/payments")
    public List<Payment> getPayments() {
        return paymentClient.getAllPayments();
    }

    @GetMapping("/payments/{id}")
    public Payment getPayment(@PathVariable Long id) {
        return paymentClient.getPaymentById(id);
    }

    @PostMapping("/payments")
    public Payment addPayment(@RequestBody Payment payment) {
        return paymentClient.addPayment(payment);
    }

    @PutMapping("/payments/{id}")
    public Payment updatePayment(@PathVariable Long id, @RequestBody Payment payment) {
        return paymentClient.updatePayment(id, payment);
    }

    @DeleteMapping("/payments/{id}")
    public String deletePayment(@PathVariable Long id) {
        return paymentClient.deletePayment(id);
    }
}
