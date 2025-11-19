package com.fuad.cinema.infrastructure.persistence.reservation;

import com.fuad.cinema.domain.reservation.ReservationStatus;
import com.fuad.cinema.infrastructure.persistence.show.ShowEntity;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "reservations")
public class ReservationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "show_id", nullable = false)
    private ShowEntity show;

    @Column(nullable = false, length = 255)
    private String customerName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ReservationStatus status;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "reservation", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<ReservedSeatEntity> seats = new LinkedHashSet<>();

    public ReservationEntity() {
    }

    public ReservationEntity(Long id,
                             ShowEntity show,
                             String customerName,
                             ReservationStatus status,
                             LocalDateTime createdAt) {
        this.id = id;
        this.show = show;
        this.customerName = customerName;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public ShowEntity getShow() {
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

    public Set<ReservedSeatEntity> getSeats() {
        return seats;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setShow(ShowEntity show) {
        this.show = show;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setSeats(Set<ReservedSeatEntity> seats) {
        this.seats = seats;
    }
}
