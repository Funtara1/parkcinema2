package com.fuad.cinema.application.show;

public class SeatStatus {

    private final int rowNumber;
    private final int seatNumber;
    private final boolean reserved;

    public SeatStatus(int rowNumber, int seatNumber, boolean reserved) {
        this.rowNumber = rowNumber;
        this.seatNumber = seatNumber;
        this.reserved = reserved;
    }

    public int getRowNumber() {
        return rowNumber;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public boolean isReserved() {
        return reserved;
    }
}
