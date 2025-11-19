package com.fuad.cinema.api.reservation;

import jakarta.validation.constraints.Min;

public class SeatRequestDto {

    @Min(1)
    private int rowNumber;

    @Min(1)
    private int seatNumber;

    public SeatRequestDto() {
    }

    public int getRowNumber() {
        return rowNumber;
    }

    public void setRowNumber(int rowNumber) {
        this.rowNumber = rowNumber;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
    }
}
