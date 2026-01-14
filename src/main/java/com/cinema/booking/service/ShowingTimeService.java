package com.cinema.booking.service;

import com.cinema.booking.model.ShowingTime;
import com.cinema.booking.repository.ShowingTimeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class ShowingTimeService {
    
    @Autowired
    private ShowingTimeRepository showingTimeRepository;
    
    public List<ShowingTime> getShowingsByMovie(Integer movieId) {
        return showingTimeRepository.findByMovie_MovieId(movieId);
    }
    
    public List<ShowingTime> getUpcomingShowings(Integer movieId) {
        return showingTimeRepository.findUpcomingShowings(movieId, LocalDateTime.now());
    }
}