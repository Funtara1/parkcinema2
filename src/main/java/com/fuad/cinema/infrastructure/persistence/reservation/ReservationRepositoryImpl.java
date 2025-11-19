package com.fuad.cinema.infrastructure.persistence.reservation;

import com.fuad.cinema.domain.reservation.Reservation;
import com.fuad.cinema.domain.reservation.ReservationRepository;
import com.fuad.cinema.domain.reservation.ReservationStatus;
import com.fuad.cinema.infrastructure.mapper.ReservationMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ReservationRepositoryImpl implements ReservationRepository {

    private final ReservationJpaRepository jpaRepository;

    public ReservationRepositoryImpl(ReservationJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Reservation save(Reservation reservation) {
        ReservationEntity entity = ReservationMapper.toEntity(reservation);
        ReservationEntity saved = jpaRepository.save(entity);
        return ReservationMapper.toDomain(saved);
    }

    @Override
    public Optional<Reservation> findById(Long id) {
        return jpaRepository.findById(id)
                .map(ReservationMapper::toDomain);
    }

    @Override
    public List<Reservation> findByShowId(Long showId) {
        return jpaRepository.findByShow_Id(showId)
                .stream()
                .map(ReservationMapper::toDomain)
                .toList();
    }

    @Override
    public boolean existsActiveReservationForSeat(Long showId, int rowNumber, int seatNumber) {
        List<ReservationStatus> activeStatuses = List.of(
                ReservationStatus.CREATED,
                ReservationStatus.PAID
        );
        return jpaRepository.existsActiveReservationForSeat(
                showId,
                rowNumber,
                seatNumber,
                activeStatuses
        );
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
