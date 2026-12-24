package homeWork12.complex_task4;

import me.nobugs.lesson.homeWork12.complex_task4.Movie;
import me.nobugs.lesson.homeWork12.complex_task4.MovieService;
import me.nobugs.lesson.homeWork12.complex_task4.Rating;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MovieServiceTest {
    private final MovieService service = new MovieService();
    private final Movie matrix = new Movie("Matrix");
    private final Movie avatar = new Movie("Avatar");

    @Test
    void averageRating() {
        service.addRating(matrix, new Rating<>(10));
        service.addRating(matrix, new Rating<>(7.0));
        assertEquals(8.5, service.getAverage(matrix), 0.001);
    }

    @Test
    void sameTitleSameMovie() {
        service.addRating(matrix, new Rating<>(9));
        assertEquals(9, service.getAverage(new Movie("Matrix")), 0.001);
    }

    @Test
    void ratingBorders() {
        assertDoesNotThrow(() -> service.addRating(matrix, new Rating<>(1)));
        assertDoesNotThrow(() -> service.addRating(matrix, new Rating<>(10)));
        assertThrows(IllegalArgumentException.class, () -> service.addRating(matrix, new Rating<>(0)));
        assertThrows(IllegalArgumentException.class, () -> service.addRating(matrix, new Rating<>(11)));
    }

    @Test
    void moviesSortedFromBestToWorst() {
        service.addRating(avatar, new Rating<>(6));
        service.addRating(matrix, new Rating<>(9));
        assertEquals(List.of(matrix,avatar), service.getMoviesSortedByRating());
    }

    @Test
    void nanRatingThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.addRating(matrix, new Rating<>(Double.NaN)));
    }

    @Test
    void averageWithoutRatingsThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.getAverage(new Movie("Unknown")));
    }
}
