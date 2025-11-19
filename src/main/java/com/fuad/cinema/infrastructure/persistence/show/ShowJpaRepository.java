package com.fuad.cinema.infrastructure.persistence.show;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ShowJpaRepository extends JpaRepository<ShowEntity, Long> {

    List<ShowEntity> findByMovie_Id(Long movieId);

    List<ShowEntity> findByStartTimeBetween(LocalDateTime from, LocalDateTime to);
}
