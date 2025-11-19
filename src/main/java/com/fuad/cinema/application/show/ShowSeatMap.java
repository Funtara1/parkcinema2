package com.fuad.cinema.application.show;

import java.util.List;

public class ShowSeatMap {

    private final Long showId;
    private final String hallName;
    private final int rows;
    private final int seatsPerRow;
    private final List<SeatStatus> seats;

    public ShowSeatMap(Long showId,
                       String hallName,
                       int rows,
                       int seatsPerRow,
                       List<SeatStatus> seats) {
        this.showId = showId;
        this.hallName = hallName;
        this.rows = rows;
        this.seatsPerRow = seatsPerRow;
        this.seats = seats;
    }

    public Long getShowId() {
        return showId;
    }

    public String getHallName() {
        return hallName;
    }

    public int getRows() {
        return rows;
    }

    public int getSeatsPerRow() {
        return seatsPerRow;
    }

    public List<SeatStatus> getSeats() {
        return seats;
    }
}
