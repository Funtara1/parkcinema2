package com.fuad.cinema.domain.hall;

import java.util.List;
import java.util.Optional;

public interface HallRepository {

    Hall save(Hall hall);

    Optional<Hall> findById(Long id);

    List<Hall> findAll();

    void deleteById(Long id);

    boolean existsById(Long id);
}
