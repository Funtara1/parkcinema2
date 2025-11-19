package com.fuad.cinema.application.hall;

public class CreateHallCommand {

    private final String name;
    private final int rows;
    private final int seatsPerRow;

    public CreateHallCommand(String name, int rows, int seatsPerRow) {
        this.name = name;
        this.rows = rows;
        this.seatsPerRow = seatsPerRow;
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
}
