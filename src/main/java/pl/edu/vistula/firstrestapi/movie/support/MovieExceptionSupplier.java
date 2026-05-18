package pl.edu.vistula.firstrestapi.movie.support;

import pl.edu.vistula.firstrestapi.movie.support.exception.MovieNotFoundException;

import java.util.function.Supplier;

public class MovieExceptionSupplier {

    public static Supplier<MovieNotFoundException> movieNotFound(Long id) {
        return () -> new MovieNotFoundException(id);
    }
}
