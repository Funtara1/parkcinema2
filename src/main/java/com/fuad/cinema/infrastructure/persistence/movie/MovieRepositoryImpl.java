package com.fuad.cinema.infrastructure.persistence.movie;

import com.fuad.cinema.domain.movie.Movie;
import com.fuad.cinema.domain.movie.MovieRepository;
import com.fuad.cinema.infrastructure.mapper.MovieMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class MovieRepositoryImpl implements MovieRepository {

    private final MovieJpaRepository jpaRepository;

    public MovieRepositoryImpl(MovieJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Movie save(Movie movie) {
        MovieEntity entity = MovieMapper.toEntity(movie);
        MovieEntity saved = jpaRepository.save(entity);
        return MovieMapper.toDomain(saved);
    }

    @Override
    public Optional<Movie> findById(Long id) {
        return jpaRepository.findById(id)
                .map(MovieMapper::toDomain);
    }

    @Override
    public List<Movie> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(MovieMapper::toDomain)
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
