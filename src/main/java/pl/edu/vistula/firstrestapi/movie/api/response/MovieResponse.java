package pl.edu.vistula.firstrestapi.movie.api.response;

public class MovieResponse {

    private final Long id;
    private final String title;
    private final String director;

    public MovieResponse(Long id, String title, String director) {
        this.id = id;
        this.title = title;
        this.director = director;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDirector() {
        return director;
    }
}
