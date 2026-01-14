package com.cinema.booking.service;

import com.cinema.booking.model.Cinema;
import com.cinema.booking.repository.CinemaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class CinemaService {
    
    @Autowired
    private CinemaRepository cinemaRepository;
    
    public List<Cinema> getAllCinemas() {
        return cinemaRepository.findAll();
    }
    
    public List<Cinema> getCinemasByState(Integer stateId) {
        return cinemaRepository.findByState_StateId(stateId);
    }
}