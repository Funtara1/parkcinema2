package com.fuad.cinema.api.reservation;

import java.time.LocalDateTime;
import java.util.List;

public class ReservationResponseDto {

    private Long id;
    private Long showId;
    private String customerName;
    private String status;
    private LocalDateTime createdAt;
    private List<SeatResponseDto> seats;

    public ReservationResponseDto() {
    }

    public ReservationResponseDto(Long id,
                                  Long showId,
                                  String customerName,
                                  String status,
                                  LocalDateTime createdAt,
                                  List<SeatResponseDto> seats) {
        this.id = id;
        this.showId = showId;
        this.customerName = customerName;
        this.status = status;
        this.createdAt = createdAt;
        this.seats = seats;
    }

    public Long getId() {
        return id;
    }

    public Long getShowId() {
        return showId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public List<SeatResponseDto> getSeats() {
        return seats;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setShowId(Long showId) {
        this.showId = showId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setSeats(List<SeatResponseDto> seats) {
        this.seats = seats;
    }
}
