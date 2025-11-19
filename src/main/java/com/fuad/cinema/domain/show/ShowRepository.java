package com.fuad.cinema.domain.show;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ShowRepository {

    Show save(Show show);

    Optional<Show> findById(Long id);

    List<Show> findAll();

    List<Show> findByMovieId(Long movieId);

    List<Show> findByStartTimeBetween(LocalDateTime from, LocalDateTime to);

    void deleteById(Long id);

    boolean existsById(Long id);
}
