package com.fuad.cinema.api.hall;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class HallRequestDto {

    @NotBlank
    private String name;

    @Min(1)
    private int rows;

    @Min(1)
    private int seatsPerRow;

    public HallRequestDto() {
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

    public void setName(String name) {
        this.name = name;
    }

    public void setRows(int rows) {
        this.rows = rows;
    }

    public void setSeatsPerRow(int seatsPerRow) {
        this.seatsPerRow = seatsPerRow;
    }
}
