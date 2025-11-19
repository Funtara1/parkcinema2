package com.fuad.cinema.infrastructure.mapper;

import com.fuad.cinema.domain.hall.Seat;
import com.fuad.cinema.domain.reservation.Reservation;
import com.fuad.cinema.infrastructure.persistence.reservation.ReservationEntity;
import com.fuad.cinema.infrastructure.persistence.reservation.ReservedSeatEntity;
import com.fuad.cinema.infrastructure.persistence.show.ShowEntity;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class ReservationMapper {

    private ReservationMapper() {
    }

    public static ReservationEntity toEntity(Reservation reservation) {
        if (reservation == null) {
            return null;
        }

        ShowEntity showRef = new ShowEntity();
        showRef.setId(reservation.getShow().getId());

        ReservationEntity entity = new ReservationEntity(
                reservation.getId(),
                showRef,
                reservation.getCustomerName(),
                reservation.getStatus(),
                reservation.getCreatedAt()
        );

        Set<ReservedSeatEntity> seatEntities = reservation.getSeats().stream()
                .map(seat -> new ReservedSeatEntity(
                        null,
                        entity,
                        seat.getRowNumber(),
                        seat.getSeatNumber()
                ))
                .collect(Collectors.toCollection(LinkedHashSet::new));

        entity.setSeats(seatEntities);

        return entity;
    }

    public static Reservation toDomain(ReservationEntity entity) {
        if (entity == null) {
            return null;
        }

        Set<Seat> seats = entity.getSeats().stream()
                .map(rs -> new Seat(rs.getRowNumber(), rs.getSeatNumber()))
                .collect(Collectors.toCollection(LinkedHashSet::new));

        return new Reservation(
                entity.getId(),
                ShowMapper.toDomain(entity.getShow()),
                entity.getCustomerName(),
                seats,
                entity.getCreatedAt(),
                entity.getStatus()
        );
    }
}
