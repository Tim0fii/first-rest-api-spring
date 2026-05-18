package pl.edu.vistula.firstrestapi.movie.api.request;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class MovieRequest {

    private final String title;
    private final String director;

    @JsonCreator
    public MovieRequest(@JsonProperty("title") String title,
                        @JsonProperty("director") String director) {
        this.title = title;
        this.director = director;
    }

    public String getTitle() {
        return title;
    }

    public String getDirector() {
        return director;
    }
}
