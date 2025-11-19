package com.fuad.cinema.api.reservation;

import com.fuad.cinema.application.reservation.CreateReservationCommand;
import com.fuad.cinema.application.reservation.ReservationService;
import com.fuad.cinema.application.reservation.SeatSelection;
import com.fuad.cinema.domain.hall.Seat;
import com.fuad.cinema.domain.reservation.Reservation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReservationResponseDto createReservation(
            @Valid @RequestBody CreateReservationRequestDto request
    ) {
        List<SeatSelection> selections = request.getSeats().stream()
                .map(s -> new SeatSelection(s.getRowNumber(), s.getSeatNumber()))
                .toList();

        CreateReservationCommand command = new CreateReservationCommand(
                request.getShowId(),
                request.getCustomerName(),
                selections
        );

        Reservation reservation = reservationService.createReservation(command);
        return toResponse(reservation);
    }

    @GetMapping("/{id}")
    public ReservationResponseDto getReservation(@PathVariable Long id) {
        Reservation reservation = reservationService.getReservation(id)
                .orElseThrow(() -> new IllegalArgumentException("Reservation not found: " + id));
        return toResponse(reservation);
    }

    @GetMapping("/by-show/{showId}")
    public List<ReservationResponseDto> listReservationsForShow(@PathVariable Long showId) {
        return reservationService.listReservationsForShow(showId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @PostMapping("/{id}/cancel")
    public ReservationResponseDto cancelReservation(@PathVariable Long id) {
        Reservation reservation = reservationService.cancelReservation(id);
        return toResponse(reservation);
    }

    @PostMapping("/{id}/pay")
    public ReservationResponseDto payForReservation(@PathVariable Long id) {
        Reservation reservation = reservationService.payForReservation(id);
        return toResponse(reservation);
    }

    private ReservationResponseDto toResponse(Reservation reservation) {
        List<SeatResponseDto> seatDtos = reservation.getSeats().stream()
                .map(this::toSeatResponse)
                .toList();

        return new ReservationResponseDto(
                reservation.getId(),
                reservation.getShow().getId(),
                reservation.getCustomerName(),
                reservation.getStatus().name(),
                reservation.getCreatedAt(),
                seatDtos
        );
    }

    private SeatResponseDto toSeatResponse(Seat seat) {
        return new SeatResponseDto(seat.getRowNumber(), seat.getSeatNumber());
    }
}
