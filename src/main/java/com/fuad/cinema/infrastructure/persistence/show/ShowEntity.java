package com.fuad.cinema.infrastructure.persistence.show;

import com.fuad.cinema.infrastructure.persistence.hall.HallEntity;
import com.fuad.cinema.infrastructure.persistence.movie.MovieEntity;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "shows")
public class ShowEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "movie_id", nullable = false)
    private MovieEntity movie;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "hall_id", nullable = false)
    private HallEntity hall;

    @Column(nullable = false)
    private LocalDateTime startTime;

    @Column(nullable = false)
    private BigDecimal price;

    public ShowEntity() {
    }

    public ShowEntity(Long id,
                      MovieEntity movie,
                      HallEntity hall,
                      LocalDateTime startTime,
                      BigDecimal price) {
        this.id = id;
        this.movie = movie;
        this.hall = hall;
        this.startTime = startTime;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public MovieEntity getMovie() {
        return movie;
    }

    public HallEntity getHall() {
        return hall;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setMovie(MovieEntity movie) {
        this.movie = movie;
    }

    public void setHall(HallEntity hall) {
        this.hall = hall;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
