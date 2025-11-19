package com.fuad.cinema.application.reservation;

import com.fuad.cinema.domain.hall.Seat;
import com.fuad.cinema.domain.reservation.Reservation;
import com.fuad.cinema.domain.reservation.ReservationRepository;
import com.fuad.cinema.domain.show.Show;
import com.fuad.cinema.domain.show.ShowRepository;
import org.springframework.stereotype.Service;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Set;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final ShowRepository showRepository;

    public ReservationService(ReservationRepository reservationRepository,
                              ShowRepository showRepository) {
        this.reservationRepository = reservationRepository;
        this.showRepository = showRepository;
    }

    public Reservation createReservation(CreateReservationCommand command) {
        Show show = showRepository.findById(command.getShowId())
                .orElseThrow(() -> new NoSuchElementException("Show not found: " + command.getShowId()));

        if (command.getSeats() == null || command.getSeats().isEmpty()) {
            throw new IllegalArgumentException("At least one seat must be selected");
        }

        Set<Seat> seats = new LinkedHashSet<>();

        for (SeatSelection selection : command.getSeats()) {
            int row = selection.getRowNumber();
            int number = selection.getSeatNumber();

            if (reservationRepository.existsActiveReservationForSeat(show.getId(), row, number)) {
                throw new IllegalStateException(
                        "Seat already reserved: row " + row + ", seat " + number
                );
            }

            seats.add(new Seat(row, number));
        }

        Reservation reservation = new Reservation(
                show,
                command.getCustomerName(),
                seats
        );

        return reservationRepository.save(reservation);
    }

    public Optional<Reservation> getReservation(Long id) {
        return reservationRepository.findById(id);
    }

    public List<Reservation> listReservationsForShow(Long showId) {
        return reservationRepository.findByShowId(showId);
    }

    public Reservation cancelReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Reservation not found: " + id));

        reservation.cancel();
        return reservationRepository.save(reservation);
    }

    public Reservation payForReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Reservation not found: " + id));

        reservation.pay();
        return reservationRepository.save(reservation);
    }
}
