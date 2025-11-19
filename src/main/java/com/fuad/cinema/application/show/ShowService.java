package com.fuad.cinema.application.show;

import com.fuad.cinema.domain.hall.Hall;
import com.fuad.cinema.domain.hall.HallRepository;
import com.fuad.cinema.domain.movie.Movie;
import com.fuad.cinema.domain.movie.MovieRepository;
import com.fuad.cinema.domain.reservation.Reservation;
import com.fuad.cinema.domain.reservation.ReservationRepository;
import com.fuad.cinema.domain.reservation.ReservationStatus;
import com.fuad.cinema.domain.show.Show;
import com.fuad.cinema.domain.show.ShowRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Set;

@Service
public class ShowService {

    private final ShowRepository showRepository;
    private final MovieRepository movieRepository;
    private final HallRepository hallRepository;
    private final ReservationRepository reservationRepository;

    public ShowService(ShowRepository showRepository,
                       MovieRepository movieRepository,
                       HallRepository hallRepository,
                       ReservationRepository reservationRepository) {
        this.showRepository = showRepository;
        this.movieRepository = movieRepository;
        this.hallRepository = hallRepository;
        this.reservationRepository = reservationRepository;
    }

    public Show createShow(CreateShowCommand command) {
        Movie movie = movieRepository.findById(command.getMovieId())
                .orElseThrow(() -> new NoSuchElementException("Movie not found: " + command.getMovieId()));

        Hall hall = hallRepository.findById(command.getHallId())
                .orElseThrow(() -> new NoSuchElementException("Hall not found: " + command.getHallId()));

        Show show = new Show(
                movie,
                hall,
                command.getStartTime(),
                command.getPrice()
        );

        return showRepository.save(show);
    }

    public Optional<Show> getShow(Long id) {
        return showRepository.findById(id);
    }

    public List<Show> listShows() {
        return showRepository.findAll();
    }

    public List<Show> listShowsByMovie(Long movieId) {
        return showRepository.findByMovieId(movieId);
    }

    public List<Show> listShowsByTimeRange(LocalDateTime from, LocalDateTime to) {
        return showRepository.findByStartTimeBetween(from, to);
    }

    public Show updateShow(UpdateShowCommand command) {
        Show existing = showRepository.findById(command.getId())
                .orElseThrow(() -> new NoSuchElementException("Show not found: " + command.getId()));

        existing.reschedule(command.getStartTime());
        existing.changePrice(command.getPrice());

        return showRepository.save(existing);
    }

    public void deleteShow(Long id) {
        if (!showRepository.existsById(id)) {
            throw new NoSuchElementException("Show not found: " + id);
        }
        showRepository.deleteById(id);
    }

    public ShowSeatMap getSeatMap(Long showId) {
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new NoSuchElementException("Show not found: " + showId));

        Hall hall = show.getHall();
        int rows = hall.getRows();
        int seatsPerRow = hall.getSeatsPerRow();

        List<Reservation> reservations = reservationRepository.findByShowId(showId);

        Set<ReservationStatus> activeStatuses = EnumSet.of(
                ReservationStatus.CREATED,
                ReservationStatus.PAID
        );

        boolean[][] reserved = new boolean[rows + 1][seatsPerRow + 1];

        for (Reservation reservation : reservations) {
            if (!activeStatuses.contains(reservation.getStatus())) {
                continue;
            }
            reservation.getSeats().forEach(seat -> {
                int r = seat.getRowNumber();
                int s = seat.getSeatNumber();
                if (r >= 1 && r <= rows && s >= 1 && s <= seatsPerRow) {
                    reserved[r][s] = true;
                }
            });
        }

        List<SeatStatus> seatStatuses = new ArrayList<>();
        for (int r = 1; r <= rows; r++) {
            for (int s = 1; s <= seatsPerRow; s++) {
                seatStatuses.add(new SeatStatus(r, s, reserved[r][s]));
            }
        }

        return new ShowSeatMap(
                show.getId(),
                hall.getName(),
                rows,
                seatsPerRow,
                seatStatuses
        );
    }
}
