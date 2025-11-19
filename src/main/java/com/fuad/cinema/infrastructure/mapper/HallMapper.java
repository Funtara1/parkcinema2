package com.fuad.cinema.infrastructure.mapper;

import com.fuad.cinema.domain.hall.Hall;
import com.fuad.cinema.infrastructure.persistence.hall.HallEntity;

public class HallMapper {

    private HallMapper() {
    }

    public static HallEntity toEntity(Hall hall) {
        if (hall == null) {
            return null;
        }
        return new HallEntity(
                hall.getId(),
                hall.getName(),
                hall.getRows(),
                hall.getSeatsPerRow()
        );
    }

    public static Hall toDomain(HallEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Hall(
                entity.getId(),
                entity.getName(),
                entity.getRows(),
                entity.getSeatsPerRow()
        );
    }
}
