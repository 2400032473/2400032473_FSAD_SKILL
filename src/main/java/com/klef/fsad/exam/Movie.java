package com.klef.fsad.exam;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "movies")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "movie_id")
    private int id;

    @Column(name = "movie_name", nullable = false, length = 100)
    private String name;

    @Column(name = "release_date")
    private LocalDate date;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "genre", length = 50)
    private String genre;

    @Column(name = "director", length = 100)
    private String director;

    @Column(name = "rating")
    private double rating;

    // Default constructor
    public Movie() {}

    // Parameterized constructor
    public Movie(String name, LocalDate date, String status, String genre, String director, double rating) {
        this.name = name;
        this.date = date;
        this.status = status;
        this.genre = genre;
        this.director = director;
        this.rating = rating;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    @Override
    public String toString() {
        return "Movie [id=" + id + ", name=" + name + ", date=" + date +
               ", status=" + status + ", genre=" + genre +
               ", director=" + director + ", rating=" + rating + "]";
    }
}
