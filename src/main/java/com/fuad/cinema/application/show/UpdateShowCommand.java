package com.fuad.cinema.application.show;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class UpdateShowCommand {

    private final Long id;
    private final LocalDateTime startTime;
    private final BigDecimal price;

    public UpdateShowCommand(Long id,
                             LocalDateTime startTime,
                             BigDecimal price) {
        this.id = id;
        this.startTime = startTime;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
