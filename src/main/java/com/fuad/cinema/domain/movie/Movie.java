package com.fuad.cinema.domain.movie;

import java.util.Objects;

public class Movie {

    private Long id;
    private String title;
    private String description;
    private int durationMinutes;
    private String ageRestriction;
    private int releaseYear;

    public Movie(String title,
                 String description,
                 int durationMinutes,
                 String ageRestriction,
                 int releaseYear) {
        setTitle(title);
        setDescription(description);
        setDurationMinutes(durationMinutes);
        setAgeRestriction(ageRestriction);
        setReleaseYear(releaseYear);
    }

    public Movie(Long id,
                 String title,
                 String description,
                 int durationMinutes,
                 String ageRestriction,
                 int releaseYear) {
        this(title, description, durationMinutes, ageRestriction, releaseYear);
        this.id = id;
    }

    public void updateDetails(String title,
                              String description,
                              int durationMinutes,
                              String ageRestriction,
                              int releaseYear) {
        setTitle(title);
        setDescription(description);
        setDurationMinutes(durationMinutes);
        setAgeRestriction(ageRestriction);
        setReleaseYear(releaseYear);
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

    protected void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title must not be empty");
        }
        this.title = title.trim();
    }

    protected void setDescription(String description) {
        this.description = description == null ? "" : description.trim();
    }

    protected void setDurationMinutes(int durationMinutes) {
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("Duration must be positive");
        }
        this.durationMinutes = durationMinutes;
    }

    protected void setAgeRestriction(String ageRestriction) {
        this.ageRestriction = ageRestriction == null ? "" : ageRestriction.trim();
    }

    protected void setReleaseYear(int releaseYear) {
        if (releaseYear < 1888) {
            throw new IllegalArgumentException("Release year is too early");
        }
        this.releaseYear = releaseYear;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Movie)) return false;

        Movie other = (Movie) o;

        if (id != null && other.id != null) {
            return Objects.equals(id, other.id);
        }

        return Objects.equals(title, other.title)
                && durationMinutes == other.durationMinutes
                && releaseYear == other.releaseYear;
    }

    @Override
    public int hashCode() {
        if (id != null) {
            return Objects.hash(id);
        }
        return Objects.hash(title, durationMinutes, releaseYear);
    }

    @Override
    public String toString() {
        return "Movie{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", durationMinutes=" + durationMinutes +
                ", ageRestriction='" + ageRestriction + '\'' +
                ", releaseYear=" + releaseYear +
                '}';
    }
}
