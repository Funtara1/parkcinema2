package com.fuad.cinema.domain.reservation;

import com.fuad.cinema.domain.hall.Hall;
import com.fuad.cinema.domain.hall.Seat;
import com.fuad.cinema.domain.show.Show;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

public class Reservation {

    private Long id;
    private Show show;
    private String customerName;
    private ReservationStatus status;
    private LocalDateTime createdAt;
    private final Set<Seat> seats = new LinkedHashSet<>();

    public Reservation(Show show,
                       String customerName,
                       Set<Seat> seats) {
        this(show, customerName, seats, LocalDateTime.now(), ReservationStatus.CREATED);
    }

    public Reservation(Show show,
                       String customerName,
                       Set<Seat> seats,
                       LocalDateTime createdAt,
                       ReservationStatus status) {
        setShow(show);
        setCustomerName(customerName);
        setCreatedAt(createdAt);
        setStatus(status);
        setSeats(seats);
    }

    public Reservation(Long id,
                       Show show,
                       String customerName,
                       Set<Seat> seats,
                       LocalDateTime createdAt,
                       ReservationStatus status) {
        this(show, customerName, seats, createdAt, status);
        this.id = id;
    }

    public void cancel() {
        if (status == ReservationStatus.CANCELED) {
            return;
        }
        status = ReservationStatus.CANCELED;
    }

    public void pay() {
        if (status != ReservationStatus.CREATED) {
            throw new IllegalStateException("Only new reservations can be paid");
        }
        status = ReservationStatus.PAID;
    }

    public Long getId() {
        return id;
    }

    public Show getShow() {
        return show;
    }

    public String getCustomerName() {
        return customerName;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Set<Seat> getSeats() {
        return Collections.unmodifiableSet(seats);
    }

    protected void setShow(Show show) {
        if (show == null) {
            throw new IllegalArgumentException("Show must not be null");
        }
        this.show = show;
    }

    protected void setCustomerName(String customerName) {
        if (customerName == null || customerName.isBlank()) {
            throw new IllegalArgumentException("Customer name must not be empty");
        }
        this.customerName = customerName.trim();
    }

    protected void setStatus(ReservationStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Status must not be null");
        }
        this.status = status;
    }

    protected void setCreatedAt(LocalDateTime createdAt) {
        if (createdAt == null) {
            throw new IllegalArgumentException("CreatedAt must not be null");
        }
        this.createdAt = createdAt;
    }

    protected void setSeats(Set<Seat> seats) {
        if (seats == null || seats.isEmpty()) {
            throw new IllegalArgumentException("Seats must not be empty");
        }

        Hall hall = show.getHall();
        LinkedHashSet<Seat> uniqueSeats = new LinkedHashSet<>();

        for (Seat seat : seats) {
            if (!hall.isValidSeat(seat.getRowNumber(), seat.getSeatNumber())) {
                throw new IllegalArgumentException("Invalid seat: " + seat);
            }
            if (!uniqueSeats.add(seat)) {
                throw new IllegalArgumentException("Duplicate seat: " + seat);
            }
        }

        this.seats.clear();
        this.seats.addAll(uniqueSeats);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Reservation)) return false;

        Reservation other = (Reservation) o;

        if (id != null && other.id != null) {
            return Objects.equals(id, other.id);
        }

        return Objects.equals(show, other.show)
                && Objects.equals(customerName, other.customerName)
                && Objects.equals(createdAt, other.createdAt);
    }

    @Override
    public int hashCode() {
        if (id != null) {
            return Objects.hash(id);
        }
        return Objects.hash(show, customerName, createdAt);
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "id=" + id +
                ", showId=" + (show != null ? show.getId() : null) +
                ", customerName='" + customerName + '\'' +
                ", status=" + status +
                ", createdAt=" + createdAt +
                ", seats=" + seats +
                '}';
    }
}
