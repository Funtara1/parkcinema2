package com.fuad.cinema.application.hall;

import com.fuad.cinema.domain.hall.Hall;
import com.fuad.cinema.domain.hall.HallRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class HallService {

    private final HallRepository hallRepository;

    public HallService(HallRepository hallRepository) {
        this.hallRepository = hallRepository;
    }

    public Hall createHall(CreateHallCommand command) {
        Hall hall = new Hall(
                command.getName(),
                command.getRows(),
                command.getSeatsPerRow()
        );
        return hallRepository.save(hall);
    }

    public Optional<Hall> getHall(Long id) {
        return hallRepository.findById(id);
    }

    public List<Hall> listHalls() {
        return hallRepository.findAll();
    }

    public Hall updateHall(UpdateHallCommand command) {
        Hall existing = hallRepository.findById(command.getId())
                .orElseThrow(() -> new NoSuchElementException("Hall not found: " + command.getId()));

        existing.updateLayout(
                command.getName(),
                command.getRows(),
                command.getSeatsPerRow()
        );

        return hallRepository.save(existing);
    }

    public void deleteHall(Long id) {
        if (!hallRepository.existsById(id)) {
            throw new NoSuchElementException("Hall not found: " + id);
        }
        hallRepository.deleteById(id);
    }
}
