package com.fuad.cinema.domain.hall;

import java.util.Objects;

public class Seat {

    private final int rowNumber;
    private final int seatNumber;

    public Seat(int rowNumber, int seatNumber) {
        if (rowNumber <= 0) {
            throw new IllegalArgumentException("Row number must be positive");
        }
        if (seatNumber <= 0) {
            throw new IllegalArgumentException("Seat number must be positive");
        }
        this.rowNumber = rowNumber;
        this.seatNumber = seatNumber;
    }

    public int getRowNumber() {
        return rowNumber;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Seat)) return false;
        Seat other = (Seat) o;
        return rowNumber == other.rowNumber
                && seatNumber == other.seatNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hash(rowNumber, seatNumber);
    }

    @Override
    public String toString() {
        return "Seat{" +
                "rowNumber=" + rowNumber +
                ", seatNumber=" + seatNumber +
                '}';
    }
}
