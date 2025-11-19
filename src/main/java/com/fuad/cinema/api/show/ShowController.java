package com.fuad.cinema.api.show;

import com.fuad.cinema.application.show.*;
import com.fuad.cinema.application.show.CreateShowCommand;
import com.fuad.cinema.application.show.UpdateShowCommand;
import com.fuad.cinema.domain.show.Show;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shows")
public class ShowController {

    private final ShowService showService;

    public ShowController(ShowService showService) {
        this.showService = showService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ShowResponseDto createShow(@Valid @RequestBody ShowRequestDto request) {
        CreateShowCommand command = new CreateShowCommand(
                request.getMovieId(),
                request.getHallId(),
                request.getStartTime(),
                request.getPrice()
        );

        Show show = showService.createShow(command);
        return toResponse(show);
    }

    @GetMapping("/{id}")
    public ShowResponseDto getShow(@PathVariable Long id) {
        Show show = showService.getShow(id)
                .orElseThrow(() -> new IllegalArgumentException("Show not found: " + id));
        return toResponse(show);
    }

    @GetMapping
    public List<ShowResponseDto> listShows() {
        return showService.listShows()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @PutMapping("/{id}")
    public ShowResponseDto updateShow(@PathVariable Long id,
                                      @Valid @RequestBody ShowRequestDto request) {
        UpdateShowCommand command = new UpdateShowCommand(
                id,
                request.getStartTime(),
                request.getPrice()
        );

        Show updated = showService.updateShow(command);
        return toResponse(updated);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteShow(@PathVariable Long id) {
        showService.deleteShow(id);
    }

    @GetMapping("/{id}/seats")
    public ShowSeatsResponseDto getSeatMap(@PathVariable Long id) {
        ShowSeatMap map = showService.getSeatMap(id);

        List<SeatStatusDto> seatDtos = map.getSeats().stream()
                .map(this::toSeatStatusDto)
                .toList();

        return new ShowSeatsResponseDto(
                map.getShowId(),
                map.getHallName(),
                map.getRows(),
                map.getSeatsPerRow(),
                seatDtos
        );
    }

    private ShowResponseDto toResponse(Show show) {
        return new ShowResponseDto(
                show.getId(),
                show.getMovie().getId(),
                show.getMovie().getTitle(),
                show.getHall().getId(),
                show.getHall().getName(),
                show.getStartTime(),
                show.getPrice()
        );
    }

    private SeatStatusDto toSeatStatusDto(SeatStatus status) {
        return new SeatStatusDto(
                status.getRowNumber(),
                status.getSeatNumber(),
                status.isReserved()
        );
    }
}
