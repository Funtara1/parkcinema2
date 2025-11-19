package com.fuad.cinema.infrastructure.persistence.reservation;

import com.fuad.cinema.domain.reservation.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ReservationJpaRepository extends JpaRepository<ReservationEntity, Long> {

    List<ReservationEntity> findByShow_Id(Long showId);

    @Query("""
            select case when count(rs) > 0 then true else false end
            from ReservedSeatEntity rs
            join rs.reservation r
            where r.show.id = :showId
              and r.status in :statuses
              and rs.rowNumber = :rowNumber
              and rs.seatNumber = :seatNumber
            """)
    boolean existsActiveReservationForSeat(Long showId,
                                          int rowNumber,
                                          int seatNumber,
                                          List<ReservationStatus> statuses);
}
