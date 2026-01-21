// src/main/java/com/tcs/gateway/feign/MovieClient.java
package com.tcs.gateway.feign;

import com.tcs.gateway.model.Movie;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "movie-service", url = "http://localhost:8082/movies")
public interface MovieClient {
    @GetMapping
    List<Movie> getAllMovies();

    @GetMapping("/{id}")
    Movie getMovieById(@PathVariable Long id);

    @PostMapping
    Movie addMovie(@RequestBody Movie movie);

    @PutMapping("/{id}")
    Movie updateMovie(@PathVariable Long id, @RequestBody Movie movie);

    @DeleteMapping("/{id}")
    String deleteMovie(@PathVariable Long id);
}
