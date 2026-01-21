// src/main/java/com/tcs/gateway/model/User.java
package com.tcs.gateway.model;

import lombok.Data;

@Data
public class User {
    private Long id;
    private String username;
    private String password;
    private String email;
    private String role;
}
