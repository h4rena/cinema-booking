package com.cinema.booking.controller;

import com.cinema.booking.model.Movie;
import com.cinema.booking.service.CinemaService;
import com.cinema.booking.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class HomeController {
    
    @Autowired
    private MovieService movieService;
    
    @Autowired
    private CinemaService cinemaService;
    
    @GetMapping("/")
    public String home(Model model) {
        List<Movie> movies = movieService.getAllMovies();
        model.addAttribute("movies", movies);
        model.addAttribute("cinemas", cinemaService.getAllCinemas());
        return "home";
    }
    
    @GetMapping("/movie/{id}")
    public String movieDetail(@PathVariable Integer id, Model model) {
        movieService.getMovieById(id).ifPresent(movie -> {
            model.addAttribute("movie", movie);
        });
        return "movie-detail";
    }
    
    @GetMapping("/movies")
    public String allMovies(Model model) {
        model.addAttribute("movies", movieService.getAllMovies());
        return "movies";
    }
}