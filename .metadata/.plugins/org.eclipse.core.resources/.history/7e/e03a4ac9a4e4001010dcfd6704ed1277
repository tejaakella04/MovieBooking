// src/main/java/com/tcs/gateway/feign/TheatreClient.java
package com.tcs.gateway.feign;

import com.tcs.gateway.model.Theatre;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "theatre-service", url = "http://localhost:8083/theatres")
public interface TheatreClient {
    @GetMapping
    List<Theatre> getAllTheatres();

    @GetMapping("/{id}")
    Theatre getTheatreById(@PathVariable Long id);

    @PostMapping
    Theatre addTheatre(@RequestBody Theatre theatre);

    @PutMapping("/{id}")
    Theatre updateTheatre(@PathVariable Long id, @RequestBody Theatre theatre);

    @DeleteMapping("/{id}")
    String deleteTheatre(@PathVariable Long id);
}
