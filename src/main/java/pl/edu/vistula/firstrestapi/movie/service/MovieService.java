package pl.edu.vistula.firstrestapi.movie.service;

import org.springframework.stereotype.Service;
import pl.edu.vistula.firstrestapi.movie.api.request.MovieRequest;
import pl.edu.vistula.firstrestapi.movie.api.request.UpdateMovieRequest;
import pl.edu.vistula.firstrestapi.movie.api.response.MovieResponse;
import pl.edu.vistula.firstrestapi.movie.domain.Movie;
import pl.edu.vistula.firstrestapi.movie.repository.MovieRepository;
import pl.edu.vistula.firstrestapi.movie.support.MovieExceptionSupplier;
import pl.edu.vistula.firstrestapi.movie.support.MovieMapper;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final MovieMapper movieMapper;

    public MovieService(MovieRepository movieRepository, MovieMapper movieMapper) {
        this.movieRepository = movieRepository;
        this.movieMapper = movieMapper;
    }

    public MovieResponse create(MovieRequest movieRequest) {
        Movie movie = movieRepository.save(movieMapper.toMovie(movieRequest));
        return movieMapper.toMovieResponse(movie);
    }

    public MovieResponse find(Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(MovieExceptionSupplier.movieNotFound(id));
        return movieMapper.toMovieResponse(movie);
    }

    public List<MovieResponse> findAll() {
        return movieRepository.findAll().stream()
                .map(movieMapper::toMovieResponse)
                .collect(Collectors.toList());
    }

    public MovieResponse update(Long id, UpdateMovieRequest updateMovieRequest) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(MovieExceptionSupplier.movieNotFound(id));
        movieRepository.save(movieMapper.toMovie(movie, updateMovieRequest));
        return movieMapper.toMovieResponse(movie);
    }

    public void delete(Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(MovieExceptionSupplier.movieNotFound(id));
        movieRepository.deleteById(movie.getId());
    }
}
