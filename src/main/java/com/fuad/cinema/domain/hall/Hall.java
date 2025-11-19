package com.fuad.cinema.domain.hall;

import java.util.Objects;

public class Hall {

    private Long id;
    private String name;
    private int rows;
    private int seatsPerRow;

    public Hall(String name, int rows, int seatsPerRow) {
        setName(name);
        setRows(rows);
        setSeatsPerRow(seatsPerRow);
    }

    public Hall(Long id, String name, int rows, int seatsPerRow) {
        this(name, rows, seatsPerRow);
        this.id = id;
    }

    public void updateLayout(String name, int rows, int seatsPerRow) {
        setName(name);
        setRows(rows);
        setSeatsPerRow(seatsPerRow);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getRows() {
        return rows;
    }

    public int getSeatsPerRow() {
        return seatsPerRow;
    }

    public int getTotalSeats() {
        return rows * seatsPerRow;
    }

    public boolean isValidSeat(int rowNumber, int seatNumber) {
        return rowNumber >= 1 && rowNumber <= rows
                && seatNumber >= 1 && seatNumber <= seatsPerRow;
    }

    protected void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Hall name must not be empty");
        }
        this.name = name.trim();
    }

    protected void setRows(int rows) {
        if (rows <= 0) {
            throw new IllegalArgumentException("Rows must be positive");
        }
        this.rows = rows;
    }

    protected void setSeatsPerRow(int seatsPerRow) {
        if (seatsPerRow <= 0) {
            throw new IllegalArgumentException("Seats per row must be positive");
        }
        this.seatsPerRow = seatsPerRow;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Hall)) return false;

        Hall other = (Hall) o;

        if (id != null && other.id != null) {
            return Objects.equals(id, other.id);
        }

        return Objects.equals(name, other.name)
                && rows == other.rows
                && seatsPerRow == other.seatsPerRow;
    }

    @Override
    public int hashCode() {
        if (id != null) {
            return Objects.hash(id);
        }
        return Objects.hash(name, rows, seatsPerRow);
    }

    @Override
    public String toString() {
        return "Hall{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", rows=" + rows +
                ", seatsPerRow=" + seatsPerRow +
                '}';
    }
}
