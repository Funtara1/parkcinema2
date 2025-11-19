package com.fuad.cinema.domain.show;

import com.fuad.cinema.domain.hall.Hall;
import com.fuad.cinema.domain.movie.Movie;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

@Getter
public class Show {

    private Long id;
    private Movie movie;
    private Hall hall;
    private LocalDateTime startTime;
    private BigDecimal price;

    public Show(Movie movie,
                Hall hall,
                LocalDateTime startTime,
                BigDecimal price) {
        setMovie(movie);
        setHall(hall);
        setStartTime(startTime);
        setPrice(price);
    }

    public Show(Long id,
                Movie movie,
                Hall hall,
                LocalDateTime startTime,
                BigDecimal price) {
        this(movie, hall, startTime, price);
        this.id = id;
    }

    public void reschedule(LocalDateTime newStartTime) {
        setStartTime(newStartTime);
    }

    public void changePrice(BigDecimal newPrice) {
        setPrice(newPrice);
    }

    protected void setMovie(Movie movie) {
        if (movie == null) {
            throw new IllegalArgumentException("Movie must not be null");
        }
        this.movie = movie;
    }

    protected void setHall(Hall hall) {
        if (hall == null) {
            throw new IllegalArgumentException("Hall must not be null");
        }
        this.hall = hall;
    }

    protected void setStartTime(LocalDateTime startTime) {
        if (startTime == null) {
            throw new IllegalArgumentException("Start time must not be null");
        }
        this.startTime = startTime;
    }

    protected void setPrice(BigDecimal price) {
        if (price == null) {
            throw new IllegalArgumentException("Price must not be null");
        }
        if (price.signum() <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        this.price = price;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Show)) return false;

        Show other = (Show) o;

        if (id != null && other.id != null) {
            return Objects.equals(id, other.id);
        }

        return Objects.equals(movie, other.movie)
                && Objects.equals(hall, other.hall)
                && Objects.equals(startTime, other.startTime);
    }

    @Override
    public int hashCode() {
        if (id != null) {
            return Objects.hash(id);
        }
        return Objects.hash(movie, hall, startTime);
    }

    @Override
    public String toString() {
        return "Show{" +
                "id=" + id +
                ", movie=" + (movie != null ? movie.getTitle() : null) +
                ", hall=" + (hall != null ? hall.getName() : null) +
                ", startTime=" + startTime +
                ", price=" + price +
                '}';
    }
}
