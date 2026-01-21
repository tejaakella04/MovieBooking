package com.tcs.booking.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tcs.booking.model.Booking;
import com.tcs.booking.repository.BookingRepository;
import com.tcs.booking.exception.BookingNotFoundException;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Override
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    @Override
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException("Booking not found with id: " + id));
    }

    @Override
    public Booking addBooking(Booking booking) {
        return bookingRepository.save(booking);
    }

    @Override
    public Booking updateBooking(Long id, Booking booking) {
        Booking existingBooking = getBookingById(id);
        existingBooking.setUserId(booking.getUserId());
        existingBooking.setShowtimeId(booking.getShowtimeId());
        existingBooking.setNumberOfSeats(booking.getNumberOfSeats());
        existingBooking.setBookingDate(booking.getBookingDate());
        existingBooking.setStatus(booking.getStatus());
        return bookingRepository.save(existingBooking);
    }

    @Override
    public void deleteBooking(Long id) {
        Booking existingBooking = getBookingById(id);
        bookingRepository.delete(existingBooking);
    }
}
