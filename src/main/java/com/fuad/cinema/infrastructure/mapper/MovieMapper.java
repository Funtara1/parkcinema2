package com.fuad.cinema.infrastructure.mapper;

import com.fuad.cinema.domain.movie.Movie;
import com.fuad.cinema.infrastructure.persistence.movie.MovieEntity;

public class MovieMapper {

    private MovieMapper() {
    }

    public static MovieEntity toEntity(Movie movie) {
        if (movie == null) {
            return null;
        }
        return new MovieEntity(
                movie.getId(),
                movie.getTitle(),
                movie.getDescription(),
                movie.getDurationMinutes(),
                movie.getAgeRestriction(),
                movie.getReleaseYear()
        );
    }

    public static Movie toDomain(MovieEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Movie(
                entity.getId(),
                entity.getTitle(),
                entity.getDescription(),
                entity.getDurationMinutes(),
                entity.getAgeRestriction(),
                entity.getReleaseYear()
        );
    }
}
