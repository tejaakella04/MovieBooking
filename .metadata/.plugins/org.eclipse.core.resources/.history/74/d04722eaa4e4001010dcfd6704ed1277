// src/main/java/com/tcs/gateway/feign/ShowtimeClient.java
package com.tcs.gateway.feign;

import com.tcs.gateway.model.Showtime;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "showtime-service", url = "http://localhost:8084/showtimes")
public interface ShowtimeClient {
    @GetMapping
    List<Showtime> getAllShowtimes();

    @GetMapping("/{id}")
    Showtime getShowtimeById(@PathVariable Long id);

    @PostMapping
    Showtime addShowtime(@RequestBody Showtime showtime);

    @PutMapping("/{id}")
    Showtime updateShowtime(@PathVariable Long id, @RequestBody Showtime showtime);

    @DeleteMapping("/{id}")
    String deleteShowtime(@PathVariable Long id);
}
