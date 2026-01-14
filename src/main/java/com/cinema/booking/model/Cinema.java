package com.cinema.booking.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "cinema")
public class Cinema {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cinema_id")
    private Integer cinemaId;
    
    @Column(name = "cinema_name", length = 200)
    private String cinemaName;
    
    @ManyToOne
    @JoinColumn(name = "state_id")
    private State state;
    
    @OneToMany(mappedBy = "cinema")
    private Set<Theatre> theatres = new HashSet<>();
    
    public Cinema() {}
    
    public Integer getCinemaId() { return cinemaId; }
    public void setCinemaId(Integer cinemaId) { this.cinemaId = cinemaId; }
    public String getCinemaName() { return cinemaName; }
    public void setCinemaName(String cinemaName) { this.cinemaName = cinemaName; }
    public State getState() { return state; }
    public void setState(State state) { this.state = state; }
    public Set<Theatre> getTheatres() { return theatres; }
    public void setTheatres(Set<Theatre> theatres) { this.theatres = theatres; }
}
