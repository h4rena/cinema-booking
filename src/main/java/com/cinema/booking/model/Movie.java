package com.cinema.booking.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "movie")
public class Movie {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "movie_id")
    private Integer movieId;
    
    @Column(name = "title", length = 200)
    private String title;
    
    @Column(name = "status", length = 20)
    private String status;
    
    @Column(name = "age_rating", length = 5)
    private String ageRating;
    
    @Column(name = "runtime_min")
    private Integer runtimeMin;
    
    @Column(name = "release_date")
    private LocalDate releaseDate;
    
    @Column(name = "trailer_link", length = 1000)
    private String trailerLink;
    
    @Column(name = "description", length = 2000)
    private String description;
    
    @Column(name = "banner_text", length = 1000)
    private String bannerText;
    
    @Column(name = "header_image", length = 1000)
    private String headerImage;
    
    @Column(name = "poster_image", length = 1000)
    private String posterImage;
    
    @Column(name = "synopsis", length = 4000)
    private String synopsis;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "director_id")
    private Director director;
    
    @ManyToMany
    @JoinTable(
        name = "movie_genre",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "genre_id")
    )
    private Set<Genre> genres = new HashSet<>();
    
    @ManyToMany
    @JoinTable(
        name = "movie_cast",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "cast_id")
    )
    private Set<CastMember> cast = new HashSet<>();
    
    @OneToMany(mappedBy = "movie")
    private Set<ShowingTime> showingTimes = new HashSet<>();
    
    // Constructeurs
    public Movie() {}
    
    // Getters et Setters
    public Integer getMovieId() {
        return movieId;
    }
    
    public void setMovieId(Integer movieId) {
        this.movieId = movieId;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getAgeRating() {
        return ageRating;
    }
    
    public void setAgeRating(String ageRating) {
        this.ageRating = ageRating;
    }
    
    public Integer getRuntimeMin() {
        return runtimeMin;
    }
    
    public void setRuntimeMin(Integer runtimeMin) {
        this.runtimeMin = runtimeMin;
    }
    
    public LocalDate getReleaseDate() {
        return releaseDate;
    }
    
    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }
    
    public String getTrailerLink() {
        return trailerLink;
    }
    
    public void setTrailerLink(String trailerLink) {
        this.trailerLink = trailerLink;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getBannerText() {
        return bannerText;
    }
    
    public void setBannerText(String bannerText) {
        this.bannerText = bannerText;
    }
    
    public String getHeaderImage() {
        return headerImage;
    }
    
    public void setHeaderImage(String headerImage) {
        this.headerImage = headerImage;
    }
    
    public String getPosterImage() {
        return posterImage;
    }
    
    public void setPosterImage(String posterImage) {
        this.posterImage = posterImage;
    }
    
    public String getSynopsis() {
        return synopsis;
    }
    
    public void setSynopsis(String synopsis) {
        this.synopsis = synopsis;
    }
    
    public Director getDirector() {
        return director;
    }
    
    public void setDirector(Director director) {
        this.director = director;
    }
    
    public Set<Genre> getGenres() {
        return genres;
    }
    
    public void setGenres(Set<Genre> genres) {
        this.genres = genres;
    }
    
    public Set<CastMember> getCast() {
        return cast;
    }
    
    public void setCast(Set<CastMember> cast) {
        this.cast = cast;
    }
    
    public Set<ShowingTime> getShowingTimes() {
        return showingTimes;
    }
    
    public void setShowingTimes(Set<ShowingTime> showingTimes) {
        this.showingTimes = showingTimes;
    }
}