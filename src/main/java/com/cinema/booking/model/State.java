package com.cinema.booking.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "state")
public class State {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "state_id")
    private Integer stateId;
    
    @Column(name = "state_name", length = 10)
    private String stateName;
    
    @OneToMany(mappedBy = "state")
    private Set<Cinema> cinemas = new HashSet<>();
    
    public State() {}
    
    public Integer getStateId() { return stateId; }
    public void setStateId(Integer stateId) { this.stateId = stateId; }
    public String getStateName() { return stateName; }
    public void setStateName(String stateName) { this.stateName = stateName; }
    public Set<Cinema> getCinemas() { return cinemas; }
    public void setCinemas(Set<Cinema> cinemas) { this.cinemas = cinemas; }
}
