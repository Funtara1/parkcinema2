package com.fuad.cinema.api.movie;

public class MovieResponseDto {

    private Long id;
    private String title;
    private String description;
    private int durationMinutes;
    private String ageRestriction;
    private int releaseYear;

    public MovieResponseDto() {
    }

    public MovieResponseDto(Long id,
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

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public void setAgeRestriction(String ageRestriction) {
        this.ageRestriction = ageRestriction;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }
}
