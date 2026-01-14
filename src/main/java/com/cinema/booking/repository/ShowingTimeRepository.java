package com.cinema.booking.repository;

import com.cinema.booking.model.ShowingTime;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ShowingTimeRepository extends JpaRepository<ShowingTime, Integer> {
    List<ShowingTime> findByMovie_MovieId(Integer movieId);
    
    @Query("SELECT st FROM ShowingTime st WHERE st.movie.movieId = :movieId AND st.showingDatetime >= :startDate")
    List<ShowingTime> findUpcomingShowings(@Param("movieId") Integer movieId, @Param("startDate") LocalDateTime startDate);
}