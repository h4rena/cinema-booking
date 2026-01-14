package com.cinema.booking.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "cast_member")
public class CastMember {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cast_id")
    private Integer castId;
    
    @Column(name = "cast_name", length = 500)
    private String castName;
    
    @ManyToMany(mappedBy = "cast")
    private Set<Movie> movies = new HashSet<>();
    
    public CastMember() {}
    
    public Integer getCastId() { return castId; }
    public void setCastId(Integer castId) { this.castId = castId; }
    public String getCastName() { return castName; }
    public void setCastName(String castName) { this.castName = castName; }
    public Set<Movie> getMovies() { return movies; }
    public void setMovies(Set<Movie> movies) { this.movies = movies; }
}
