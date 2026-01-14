package com.cinema.booking.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "theatre")
public class Theatre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "theatre_id")
    private Integer theatreId;
    
    @ManyToOne
    @JoinColumn(name = "cinema_id")
    private Cinema cinema;
    
    @Column(name = "theatre_num", length = 5)
    private String theatreNum;
    
    @OneToMany(mappedBy = "theatre")
    private Set<ShowingTime> showingTimes = new HashSet<>();
    
    public Theatre() {}
    
    public Integer getTheatreId() { return theatreId; }
    public void setTheatreId(Integer theatreId) { this.theatreId = theatreId; }
    public Cinema getCinema() { return cinema; }
    public void setCinema(Cinema cinema) { this.cinema = cinema; }
    public String getTheatreNum() { return theatreNum; }
    public void setTheatreNum(String theatreNum) { this.theatreNum = theatreNum; }
    public Set<ShowingTime> getShowingTimes() { return showingTimes; }
    public void setShowingTimes(Set<ShowingTime> showingTimes) { this.showingTimes = showingTimes; }
}
