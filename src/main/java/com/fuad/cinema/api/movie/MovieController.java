package com.fuad.cinema.api.movie;

import com.fuad.cinema.application.movie.CreateMovieCommand;
import com.fuad.cinema.application.movie.MovieService;
import com.fuad.cinema.application.movie.UpdateMovieCommand;
import com.fuad.cinema.domain.movie.Movie;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MovieResponseDto createMovie(@Valid @RequestBody MovieRequestDto request) {
        CreateMovieCommand command = new CreateMovieCommand(
                request.getTitle(),
                request.getDescription(),
                request.getDurationMinutes(),
                request.getAgeRestriction(),
                request.getReleaseYear()
        );

        Movie movie = movieService.createMovie(command);
        return toResponse(movie);
    }

    @GetMapping("/{id}")
    public MovieResponseDto getMovie(@PathVariable Long id) {
        Movie movie = movieService.getMovie(id)
                .orElseThrow(() -> new IllegalArgumentException("Movie not found: " + id));
        return toResponse(movie);
    }

    @GetMapping
    public List<MovieResponseDto> listMovies() {
        return movieService.listMovies()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @PutMapping("/{id}")
    public MovieResponseDto updateMovie(@PathVariable Long id,
                                        @Valid @RequestBody MovieRequestDto request) {
        UpdateMovieCommand command = new UpdateMovieCommand(
                id,
                request.getTitle(),
                request.getDescription(),
                request.getDurationMinutes(),
                request.getAgeRestriction(),
                request.getReleaseYear()
        );

        Movie updated = movieService.updateMovie(command);
        return toResponse(updated);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMovie(@PathVariable Long id) {
        movieService.deleteMovie(id);
    }

    private MovieResponseDto toResponse(Movie movie) {
        return new MovieResponseDto(
                movie.getId(),
                movie.getTitle(),
                movie.getDescription(),
                movie.getDurationMinutes(),
                movie.getAgeRestriction(),
                movie.getReleaseYear()
        );
    }
}
