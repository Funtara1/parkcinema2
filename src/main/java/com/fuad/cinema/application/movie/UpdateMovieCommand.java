package com.fuad.cinema.application.movie;

public class UpdateMovieCommand {

    private final Long id;
    private final String title;
    private final String description;
    private final int durationMinutes;
    private final String ageRestriction;
    private final int releaseYear;

    public UpdateMovieCommand(Long id,
                              String title,
                              String description,
                              int durationMinutes,
                              String ageRestriction,
                              int releaseYear) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.durationMinutes = durationMinutes;
        this.ageRestriction = ageRestriction;
        this.releaseYear = releaseYear;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getAgeRestriction() {
        return ageRestriction;
    }

    public int getReleaseYear() {
        return releaseYear;
    }
}
