package com.tcs.theatre.service;

import java.util.List;
import com.tcs.theatre.model.Theatre;

public interface TheatreService {
    List<Theatre> getAllTheatres();
    Theatre getTheatreById(Long id);
    Theatre addTheatre(Theatre theatre);
    Theatre updateTheatre(Long id, Theatre theatre);
    void deleteTheatre(Long id);
}
