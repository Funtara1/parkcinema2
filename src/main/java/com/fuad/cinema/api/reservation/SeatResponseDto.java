package com.fuad.cinema.api.reservation;

import com.fuad.cinema.domain.hall.Seat;

public class SeatResponseDto {

    private int rowNumber;
    private int seatNumber;

    public SeatResponseDto() {
    }

    public SeatResponseDto(int rowNumber, int seatNumber) {
        this.rowNumber = rowNumber;
        this.seatNumber = seatNumber;
    }

    public int getRowNumber() {
        return rowNumber;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public void setRowNumber(int rowNumber) {
        this.rowNumber = rowNumber;
    }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
    }
}
