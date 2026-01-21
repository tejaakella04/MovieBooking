package com.tcs.theatre.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tcs.theatre.model.Theatre;
import com.tcs.theatre.repository.TheatreRepository;
import com.tcs.theatre.exception.TheatreNotFoundException;

@Service
public class TheatreServiceImpl implements TheatreService {

    @Autowired
    private TheatreRepository theatreRepository;

    @Override
    public List<Theatre> getAllTheatres() {
        return theatreRepository.findAll();
    }

    @Override
    public Theatre getTheatreById(Long id) {
        return theatreRepository.findById(id)
                .orElseThrow(() -> new TheatreNotFoundException("Theatre not found with id: " + id));
    }

    @Override
    public Theatre addTheatre(Theatre theatre) {
        return theatreRepository.save(theatre);
    }

    @Override
    public Theatre updateTheatre(Long id, Theatre theatre) {
        Theatre existingTheatre = getTheatreById(id);
        existingTheatre.setName(theatre.getName());
        existingTheatre.setLocation(theatre.getLocation());
        existingTheatre.setTotalScreens(theatre.getTotalScreens());
        return theatreRepository.save(existingTheatre);
    }

    @Override
    public void deleteTheatre(Long id) {
        Theatre existingTheatre = getTheatreById(id);
        theatreRepository.delete(existingTheatre);
    }
}
