package com.fuad.cinema.infrastructure.persistence.movie;

import org.springframework.data.jpa.repository.JpaRepository;


public interface MovieJpaRepository extends JpaRepository<MovieEntity, Long> {
}
