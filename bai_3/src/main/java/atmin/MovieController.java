package atmin;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/atmin/v1/movies")
public class MovieController {

    private static final List<Movie> MOVIE_DATA = new ArrayList<>();
    static {
        MOVIE_DATA.add(new Movie("M001", "Inception", "Sci-Fi", 8.8));
        MOVIE_DATA.add(new Movie("M002", "Interstellar", "Sci-Fi", 8.7));
        MOVIE_DATA.add(new Movie("M003", "Parasite", "Drama", 8.6));
    }

    @GetMapping
    public List<Movie> getMoviesByGenre(@RequestParam(value = "genre", required = false) String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            return MOVIE_DATA;
        }
        return MOVIE_DATA.stream()
                .filter(m -> m.getGenre().equalsIgnoreCase(genre))
                .collect(Collectors.toList());
    }

    @GetMapping("/{movieId}")
    public Movie getMovieById(@PathVariable String movieId) {
        return MOVIE_DATA.stream()
                .filter(m -> m.getMovieId().equalsIgnoreCase(movieId))
                .findFirst()
                .orElse(null);
    }


}