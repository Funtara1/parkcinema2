package com.fuad.cinema.application.reservation;

public class SeatSelection {

    private final int rowNumber;
    private final int seatNumber;

    public SeatSelection(int rowNumber, int seatNumber) {
        this.rowNumber = rowNumber;
        this.seatNumber = seatNumber;
    }

    public int getRowNumber() {
        return rowNumber;
    }

    public int getSeatNumber() {
        return seatNumber;
    }
}
