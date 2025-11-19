package com.fuad.cinema.api.show;

public class SeatStatusDto {

    private int rowNumber;
    private int seatNumber;
    private boolean reserved;

    public SeatStatusDto() {
    }

    public SeatStatusDto(int rowNumber, int seatNumber, boolean reserved) {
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

    public void setRowNumber(int rowNumber) {
        this.rowNumber = rowNumber;
    }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    public void setReserved(boolean reserved) {
        this.reserved = reserved;
    }
}
