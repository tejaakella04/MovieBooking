// src/main/java/com/tcs/gateway/model/Movie.java
package com.tcs.gateway.model;

import lombok.Data;

@Data
public class Movie {
    private Long id;
    private String title;
    private String genre;
    private int duration;
    private String language;
    private String releaseDate;

}
