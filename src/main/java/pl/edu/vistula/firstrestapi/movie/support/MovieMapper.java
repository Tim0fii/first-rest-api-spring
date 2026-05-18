package pl.edu.vistula.firstrestapi.movie.support;

import org.springframework.stereotype.Component;
import pl.edu.vistula.firstrestapi.movie.api.request.MovieRequest;
import pl.edu.vistula.firstrestapi.movie.api.request.UpdateMovieRequest;
import pl.edu.vistula.firstrestapi.movie.api.response.MovieResponse;
import pl.edu.vistula.firstrestapi.movie.domain.Movie;

@Component
public class MovieMapper {

    public Movie toMovie(MovieRequest movieRequest) {
        return new Movie(movieRequest.getTitle(), movieRequest.getDirector());
    }

    public Movie toMovie(Movie movie, UpdateMovieRequest updateMovieRequest) {
        movie.setTitle(updateMovieRequest.getTitle());
        movie.setDirector(updateMovieRequest.getDirector());
        return movie;
    }

    public MovieResponse toMovieResponse(Movie movie) {
        return new MovieResponse(movie.getId(), movie.getTitle(), movie.getDirector());
    }
}
