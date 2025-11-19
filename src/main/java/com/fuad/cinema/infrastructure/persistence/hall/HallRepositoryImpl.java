package com.fuad.cinema.infrastructure.persistence.hall;

import com.fuad.cinema.domain.hall.Hall;
import com.fuad.cinema.domain.hall.HallRepository;
import com.fuad.cinema.infrastructure.mapper.HallMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class HallRepositoryImpl implements HallRepository {

    private final HallJpaRepository jpaRepository;

    public HallRepositoryImpl(HallJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Hall save(Hall hall) {
        HallEntity entity = HallMapper.toEntity(hall);
        HallEntity saved = jpaRepository.save(entity);
        return HallMapper.toDomain(saved);
    }

    @Override
    public Optional<Hall> findById(Long id) {
        return jpaRepository.findById(id)
                .map(HallMapper::toDomain);
    }

    @Override
    public List<Hall> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(HallMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }
}
