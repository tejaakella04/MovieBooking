// src/main/java/com/tcs/gateway/feign/UserClient.java
package com.tcs.gateway.feign;

import com.tcs.gateway.model.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "user-service", url = "http://localhost:8087/users")
public interface UserClient {
    @PostMapping("/register")
    User register(@RequestBody User user);

    @PostMapping("/login")
    String login(@RequestParam String username, @RequestParam String password);
}
