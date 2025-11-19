package com.fuad.cinema.infrastructure.persistence.show;

import com.fuad.cinema.domain.show.Show;
import com.fuad.cinema.domain.show.ShowRepository;
import com.fuad.cinema.infrastructure.mapper.ShowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class ShowRepositoryImpl implements ShowRepository {

    private final ShowJpaRepository jpaRepository;

    public ShowRepositoryImpl(ShowJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Show save(Show show) {
        ShowEntity entity = ShowMapper.toEntity(show);
        ShowEntity saved = jpaRepository.save(entity);
        return ShowMapper.toDomain(saved);
    }

    @Override
    public Optional<Show> findById(Long id) {
        return jpaRepository.findById(id)
                .map(ShowMapper::toDomain);
    }

    @Override
    public List<Show> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(ShowMapper::toDomain)
                .toList();
    }

    @Override
    public List<Show> findByMovieId(Long movieId) {
        return jpaRepository.findByMovie_Id(movieId)
                .stream()
                .map(ShowMapper::toDomain)
                .toList();
    }

    @Override
    public List<Show> findByStartTimeBetween(LocalDateTime from, LocalDateTime to) {
        return jpaRepository.findByStartTimeBetween(from, to)
                .stream()
                .map(ShowMapper::toDomain)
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
