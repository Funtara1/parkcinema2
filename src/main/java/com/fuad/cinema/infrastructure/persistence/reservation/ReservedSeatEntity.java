package com.fuad.cinema.infrastructure.persistence.reservation;

import jakarta.persistence.*;

@Entity
@Table(name = "reserved_seats",
       uniqueConstraints = {
               @UniqueConstraint(
                       name = "uk_reservation_seat",
                       columnNames = {"reservation_id", "row_number", "seat_number"}
               )
       })
public class ReservedSeatEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "reservation_id", nullable = false)
    private ReservationEntity reservation;

    @Column(name = "row_number", nullable = false)
    private int rowNumber;

    @Column(name = "seat_number", nullable = false)
    private int seatNumber;

    public ReservedSeatEntity() {
    }

    public ReservedSeatEntity(Long id,
                              ReservationEntity reservation,
                              int rowNumber,
                              int seatNumber) {
        this.id = id;
        this.reservation = reservation;
        this.rowNumber = rowNumber;
        this.seatNumber = seatNumber;
    }

    public Long getId() {
        return id;
    }

    public ReservationEntity getReservation() {
        return reservation;
    }

    public int getRowNumber() {
        return rowNumber;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setReservation(ReservationEntity reservation) {
        this.reservation = reservation;
    }

    public void setRowNumber(int rowNumber) {
        this.rowNumber = rowNumber;
    }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
    }
}
