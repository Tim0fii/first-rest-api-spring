package pl.edu.vistula.firstrestapi.movie.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.edu.vistula.firstrestapi.movie.domain.Movie;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {
}
