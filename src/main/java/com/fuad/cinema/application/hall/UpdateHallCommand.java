package com.fuad.cinema.application.hall;

public class UpdateHallCommand {

    private final Long id;
    private final String name;
    private final int rows;
    private final int seatsPerRow;

    public UpdateHallCommand(Long id, String name, int rows, int seatsPerRow) {
        this.id = id;
        this.name = name;
        this.rows = rows;
        this.seatsPerRow = seatsPerRow;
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
}
