package com.fuad.cinema.application.movie;

public class CreateMovieCommand {

    private final String title;
    private final String description;
    private final int durationMinutes;
    private final String ageRestriction;
    private final int releaseYear;

    public CreateMovieCommand(String title,
                              String description,
                              int durationMinutes,
                              String ageRestriction,
                              int releaseYear) {
        this.title = title;
        this.description = description;
        this.durationMinutes = durationMinutes;
        this.ageRestriction = ageRestriction;
        this.releaseYear = releaseYear;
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
