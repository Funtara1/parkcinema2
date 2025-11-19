package com.fuad.cinema.api.show;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Setter
@Getter
public class ShowResponseDto {

    private Long id;
    private Long movieId;
    private String movieTitle;
    private Long hallId;
    private String hallName;
    private LocalDateTime startTime;
    private BigDecimal price;

    public ShowResponseDto() {
    }

    public ShowResponseDto(Long id,
                           Long movieId,
                           String movieTitle,
                           Long hallId,
                           String hallName,
                           LocalDateTime startTime,
                           BigDecimal price) {
        this.id = id;
        this.movieId = movieId;
        this.movieTitle = movieTitle;
        this.hallId = hallId;
        this.hallName = hallName;
        this.startTime = startTime;
        this.price = price;
    }

}
