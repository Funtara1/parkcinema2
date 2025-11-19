package com.fuad.cinema.application.show;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CreateShowCommand {

    private final Long movieId;
    private final Long hallId;
    private final LocalDateTime startTime;
    private final BigDecimal price;

    public CreateShowCommand(Long movieId,
                             Long hallId,
                             LocalDateTime startTime,
                             BigDecimal price) {
        this.movieId = movieId;
        this.hallId = hallId;
        this.startTime = startTime;
        this.price = price;
    }

    public Long getMovieId() {
        return movieId;
    }

    public Long getHallId() {
        return hallId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
