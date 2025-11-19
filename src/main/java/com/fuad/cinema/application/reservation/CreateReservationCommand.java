package com.fuad.cinema.application.reservation;

import java.util.List;

public class CreateReservationCommand {

    private final Long showId;
    private final String customerName;
    private final List<SeatSelection> seats;

    public CreateReservationCommand(Long showId,
                                    String customerName,
                                    List<SeatSelection> seats) {
        this.showId = showId;
        this.customerName = customerName;
        this.seats = seats;
    }

    public Long getShowId() {
        return showId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<SeatSelection> getSeats() {
        return seats;
    }
}
