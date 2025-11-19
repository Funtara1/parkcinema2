package com.fuad.cinema.application.movie;

import com.fuad.cinema.domain.movie.Movie;
import com.fuad.cinema.domain.movie.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public Movie createMovie(CreateMovieCommand command) {
        Movie movie = new Movie(
                command.getTitle(),
                command.getDescription(),
                command.getDurationMinutes(),
                command.getAgeRestriction(),
                command.getReleaseYear()
        );
        return movieRepository.save(movie);
    }

    public Optional<Movie> getMovie(Long id) {
        return movieRepository.findById(id);
    }

    public List<Movie> listMovies() {
        return movieRepository.findAll();
    }

    public Movie updateMovie(UpdateMovieCommand command) {
        Movie existing = movieRepository.findById(command.getId())
                .orElseThrow(() -> new NoSuchElementException("Movie not found: " + command.getId()));

        existing.updateDetails(
                command.getTitle(),
                command.getDescription(),
                command.getDurationMinutes(),
                command.getAgeRestriction(),
                command.getReleaseYear()
        );

        return movieRepository.save(existing);
    }

    public void deleteMovie(Long id) {
        if (!movieRepository.existsById(id)) {
            throw new NoSuchElementException("Movie not found: " + id);
        }
        movieRepository.deleteById(id);
    }
}
