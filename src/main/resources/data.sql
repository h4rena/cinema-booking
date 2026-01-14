-- Insert Directors
INSERT INTO director (director_id, first_name, last_name, birth_date, bio) VALUES
(1, 'Kelsey', 'Mann', NULL, 'Réalisateur de Inside Out 2'),
(2, 'Christopher', 'Nolan', NULL, 'Réalisateur de science-fiction');

-- Insert Genres
INSERT INTO genre (genre_id, genre_name) VALUES
(1, 'Animation'),
(2, 'Comédie'),
(3, 'Drame'),
(4, 'Action'),
(5, 'Science-Fiction');

-- Insert Movies
INSERT INTO movie (movie_id, title, status, age_rating, runtime_min, release_date, trailer_link, description, banner_text, header_image, poster_image, synopsis, director_id) VALUES
(1, 'Inside Out 2', 'À L''AFFICHE', 'PG', 96, '2024-06-14', 'https://www.youtube.com/embed/...', 'Découvrez les nouvelles émotions de Riley', 'À L''AFFICHE', '/images/headers/inside-out-2.jpg', '/images/posters/inside-out-2.jpg', 'Riley se rend compte que quelque chose de nouveau se prépare pour sa vie.', 1),
(2, 'Dune: Part Two', 'À L''AFFICHE', 'PG-13', 166, '2024-02-29', 'https://www.youtube.com/embed/...', 'L''épopée continue sur la planète Arrakis', 'À L''AFFICHE', '/images/headers/dune-2.jpg', '/images/posters/dune-2.jpg', 'Paul Atreides voyage vers Arrakis pour accomplir sa destinée.', 2);

-- Insert Movie Genres (relationships)
INSERT INTO movie_genre (movie_id, genre_id) VALUES
(1, 1), (1, 2), (1, 3),
(2, 4), (2, 5);

-- Insert Cinemas
INSERT INTO cinema (cinema_id, cinema_name, address, city, phone, email) VALUES
(1, 'Cinema Plaza Downtown', '123 Main Street', 'Nairobi', '+254712345678', 'downtown@cinema.co.ke'),
(2, 'Cinema Westgate', '456 Airport Road', 'Nairobi', '+254712345679', 'westgate@cinema.co.ke');

-- Insert Theatres
INSERT INTO theatre (theatre_id, theatre_number, capacity, cinema_id) VALUES
(1, 1, 100, 1),
(2, 2, 120, 1),
(3, 1, 90, 2);

-- Insert ShowingTimes
INSERT INTO showing_time (showing_time_id, showing_date, showing_time, theatre_id, movie_id) VALUES
(1, '2026-01-15', '14:00:00', 1, 1),
(2, '2026-01-15', '16:30:00', 2, 1),
(3, '2026-01-15', '19:00:00', 1, 2),
(4, '2026-01-16', '14:00:00', 1, 1);
