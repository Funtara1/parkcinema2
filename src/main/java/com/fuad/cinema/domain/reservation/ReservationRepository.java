package com.fuad.cinema.domain.reservation;

import java.util.List;
import java.util.Optional;

public interface ReservationRepository {

    Reservation save(Reservation reservation);

    Optional<Reservation> findById(Long id);

    List<Reservation> findByShowId(Long showId);

    boolean existsActiveReservationForSeat(Long showId, int rowNumber, int seatNumber);

    void deleteById(Long id);

    boolean existsById(Long id);
}
