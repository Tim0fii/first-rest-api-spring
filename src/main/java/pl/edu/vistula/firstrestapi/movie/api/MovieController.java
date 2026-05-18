package pl.edu.vistula.firstrestapi.movie.api;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.edu.vistula.firstrestapi.movie.api.request.MovieRequest;
import pl.edu.vistula.firstrestapi.movie.api.request.UpdateMovieRequest;
import pl.edu.vistula.firstrestapi.movie.api.response.MovieResponse;
import pl.edu.vistula.firstrestapi.movie.service.MovieService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @PostMapping
    @Operation(summary = "Create movie")
    public ResponseEntity<MovieResponse> create(@RequestBody MovieRequest movieRequest) {
        MovieResponse movieResponse = movieService.create(movieRequest);
        return new ResponseEntity<>(movieResponse, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Find movie by id")
    public ResponseEntity<MovieResponse> find(@PathVariable Long id) {
        MovieResponse movieResponse = movieService.find(id);
        return ResponseEntity.status(HttpStatus.OK).body(movieResponse);
    }

    @GetMapping
    @Operation(summary = "Find all movies")
    public ResponseEntity<List<MovieResponse>> findAll() {
        List<MovieResponse> movieResponses = movieService.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(movieResponses);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update movie")
    public ResponseEntity<MovieResponse> update(@PathVariable Long id,
                                                @RequestBody UpdateMovieRequest updateMovieRequest) {
        MovieResponse movieResponse = movieService.update(id, updateMovieRequest);
        return ResponseEntity.status(HttpStatus.OK).body(movieResponse);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete movie")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        movieService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
