package com.tcs.movie.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tcs.movie.model.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
