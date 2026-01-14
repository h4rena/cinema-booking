package com.cinema.booking.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "showing_time")
public class ShowingTime {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "time_id")
    private Integer timeId;
    
    @ManyToOne
    @JoinColumn(name = "movie_id")
    private Movie movie;
    
    @ManyToOne
    @JoinColumn(name = "theatre_id")
    private Theatre theatre;
    
    @Column(name = "showing_datetime")
    private LocalDateTime showingDatetime;
    
    @ManyToMany
    @JoinTable(
        name = "showing_feature",
        joinColumns = @JoinColumn(name = "showing_id"),
        inverseJoinColumns = @JoinColumn(name = "feature_id")
    )
    private Set<Feature> features = new HashSet<>();
    
    public ShowingTime() {}
    
    public Integer getTimeId() { return timeId; }
    public void setTimeId(Integer timeId) { this.timeId = timeId; }
    public Movie getMovie() { return movie; }
    public void setMovie(Movie movie) { this.movie = movie; }
    public Theatre getTheatre() { return theatre; }
    public void setTheatre(Theatre theatre) { this.theatre = theatre; }
    public LocalDateTime getShowingDatetime() { return showingDatetime; }
    public void setShowingDatetime(LocalDateTime showingDatetime) { this.showingDatetime = showingDatetime; }
    public Set<Feature> getFeatures() { return features; }
    public void setFeatures(Set<Feature> features) { this.features = features; }
}
