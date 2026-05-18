package pl.edu.vistula.firstrestapi.movie.api.request;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class UpdateMovieRequest extends MovieRequest {

    private final Long id;

    @JsonCreator
    public UpdateMovieRequest(@JsonProperty("title") String title,
                              @JsonProperty("director") String director,
                              @JsonProperty("id") Long id) {
        super(title, director);
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}
