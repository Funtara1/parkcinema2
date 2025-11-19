package com.fuad.cinema.infrastructure.persistence.hall;

import org.springframework.data.jpa.repository.JpaRepository;

public interface HallJpaRepository extends JpaRepository<HallEntity, Long> {
}
