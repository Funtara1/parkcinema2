package com.fuad.cinema.infrastructure.mapper;

import com.fuad.cinema.domain.show.Show;
import com.fuad.cinema.infrastructure.persistence.hall.HallEntity;
import com.fuad.cinema.infrastructure.persistence.movie.MovieEntity;
import com.fuad.cinema.infrastructure.persistence.show.ShowEntity;

public class ShowMapper {

    private ShowMapper() {
    }

    public static ShowEntity toEntity(Show show) {
        if (show == null) {
            return null;
        }

        MovieEntity movieRef = new MovieEntity();
        movieRef.setId(show.getMovie().getId());
        movieRef.setTitle(show.getMovie().getTitle());
        movieRef.setDurationMinutes(show.getMovie().getDurationMinutes());
        movieRef.setReleaseYear(show.getMovie().getReleaseYear());

        HallEntity hallRef = new HallEntity();
        hallRef.setId(show.getHall().getId());
        hallRef.setSeatsPerRow(show.getHall().getSeatsPerRow());
        hallRef.setRows(show.getHall().getRows());
        hallRef.setName(show.getHall().getName());

        return new ShowEntity(
                show.getId(),
                movieRef,
                hallRef,
                show.getStartTime(),
                show.getPrice()
        );
    }

    public static Show toDomain(ShowEntity entity) {
        if (entity == null) {
            return null;
        }

        return new Show(
                entity.getId(),
                MovieMapper.toDomain(entity.getMovie()),
                HallMapper.toDomain(entity.getHall()),
                entity.getStartTime(),
                entity.getPrice()
        );
    }
}
