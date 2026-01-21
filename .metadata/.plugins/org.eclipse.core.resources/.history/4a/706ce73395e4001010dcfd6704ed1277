package com.tcs.showtime.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tcs.showtime.model.Showtime;
import com.tcs.showtime.repository.ShowtimeRepository;
import com.tcs.showtime.exception.ShowtimeNotFoundException;

@Service
public class ShowtimeServiceImpl implements ShowtimeService {

    @Autowired
    private ShowtimeRepository showtimeRepository;

    @Override
    public List<Showtime> getAllShowtimes() {
        return showtimeRepository.findAll();
    }

    @Override
    public Showtime getShowtimeById(Long id) {
        return showtimeRepository.findById(id)
                .orElseThrow(() -> new ShowtimeNotFoundException("Showtime not found with id: " + id));
    }

    @Override
    public Showtime addShowtime(Showtime showtime) {
        return showtimeRepository.save(showtime);
    }

    @Override
    public Showtime updateShowtime(Long id, Showtime showtime) {
        Showtime existingShowtime = getShowtimeById(id);
        existingShowtime.setMovieId(showtime.getMovieId());
        existingShowtime.setTheatreId(showtime.getTheatreId());
        existingShowtime.setShowDate(showtime.getShowDate());
        existingShowtime.setShowTime(showtime.getShowTime());
        existingShowtime.setAvailableSeats(showtime.getAvailableSeats());
        return showtimeRepository.save(existingShowtime);
    }

    @Override
    public void deleteShowtime(Long id) {
        Showtime existingShowtime = getShowtimeById(id);
        showtimeRepository.delete(existingShowtime);
    }
}
