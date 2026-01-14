package com.cinema.booking.service;

import com.cinema.booking.model.Movie;
import com.cinema.booking.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MovieService {
    
    @Autowired
    private MovieRepository movieRepository;
    
    public List<Movie> getAllMovies() {
        return movieRepository.findAllWithDetails();
    }
    
    public List<Movie> getMoviesByStatus(String status) {
        return movieRepository.findByStatus(status);
    }
    
    public Optional<Movie> getMovieById(Integer id) {
        return movieRepository.findById(id);
    }
    
    public Movie saveMovie(Movie movie) {
        return movieRepository.save(movie);
    }
}