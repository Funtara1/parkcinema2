package com.fuad.cinema.api.reservation;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class CreateReservationRequestDto {

    @NotNull
    private Long showId;

    @NotBlank
    private String customerName;

    @NotNull
    private List<SeatRequestDto> seats;

    public CreateReservationRequestDto() {
    }

    public Long getShowId() {
        return showId;
    }

    public void setShowId(Long showId) {
        this.showId = showId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public List<SeatRequestDto> getSeats() {
        return seats;
    }

    public void setSeats(List<SeatRequestDto> seats) {
        this.seats = seats;
    }
}
