package com.fuad.cinema.api.hall;

import com.fuad.cinema.application.hall.CreateHallCommand;
import com.fuad.cinema.application.hall.HallService;
import com.fuad.cinema.application.hall.UpdateHallCommand;
import com.fuad.cinema.domain.hall.Hall;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/halls")
public class HallController {

    private final HallService hallService;

    public HallController(HallService hallService) {
        this.hallService = hallService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public HallResponseDto createHall(@Valid @RequestBody HallRequestDto request) {
        CreateHallCommand command = new CreateHallCommand(
                request.getName(),
                request.getRows(),
                request.getSeatsPerRow()
        );

        Hall hall = hallService.createHall(command);
        return toResponse(hall);
    }

    @GetMapping("/{id}")
    public HallResponseDto getHall(@PathVariable Long id) {
        Hall hall = hallService.getHall(id)
                .orElseThrow(() -> new IllegalArgumentException("Hall not found: " + id));
        return toResponse(hall);
    }

    @GetMapping
    public List<HallResponseDto> listHalls() {
        return hallService.listHalls()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @PutMapping("/{id}")
    public HallResponseDto updateHall(@PathVariable Long id,
                                      @Valid @RequestBody HallRequestDto request) {
        UpdateHallCommand command = new UpdateHallCommand(
                id,
                request.getName(),
                request.getRows(),
                request.getSeatsPerRow()
        );

        Hall updated = hallService.updateHall(command);
        return toResponse(updated);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteHall(@PathVariable Long id) {
        hallService.deleteHall(id);
    }

    private HallResponseDto toResponse(Hall hall) {
        return new HallResponseDto(
                hall.getId(),
                hall.getName(),
                hall.getRows(),
                hall.getSeatsPerRow()
        );
    }
}
