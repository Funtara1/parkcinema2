package com.fuad.cinema.api.show;

import java.util.List;

public class ShowSeatsResponseDto {

    private Long showId;
    private String hallName;
    private int rows;
    private int seatsPerRow;
    private List<SeatStatusDto> seats;

    public ShowSeatsResponseDto() {
    }

    public ShowSeatsResponseDto(Long showId,
                                String hallName,
                                int rows,
                                int seatsPerRow,
                                List<SeatStatusDto> seats) {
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

    public List<SeatStatusDto> getSeats() {
        return seats;
    }

    public void setShowId(Long showId) {
        this.showId = showId;
    }

    public void setHallName(String hallName) {
        this.hallName = hallName;
    }

    public void setRows(int rows) {
        this.rows = rows;
    }

    public void setSeatsPerRow(int seatsPerRow) {
        this.seatsPerRow = seatsPerRow;
    }

    public void setSeats(List<SeatStatusDto> seats) {
        this.seats = seats;
    }
}
