package me.nobugs.lesson.homeWork12.complex_task4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MovieService {
    private final Map<Movie, List<Rating<?>>> ratings = new HashMap<>();

    public synchronized void addRating(Movie movie, Rating<?> rating) {
        double value = rating.getValue().doubleValue();
        if (Double.isNaN(value) || value < 1 || value > 10) {
            throw new IllegalArgumentException("Rating must be from 1 to 10: " + value);
        }
        if (!ratings.containsKey(movie)) {
            ratings.put(movie, new ArrayList<>());
        }
        ratings.get(movie).add(rating);
    }

    public synchronized double getAverage(Movie movie) {
        return ratings.getOrDefault(movie, List.of()).stream()
                .mapToDouble(rating -> rating.getValue().doubleValue())
                .average()
                .orElseThrow(() -> new IllegalArgumentException("No ratings for movie: " + movie.getTitle()));
    }

    public synchronized List<Movie> getMoviesSortedByRating() {
        return ratings.keySet().stream()
                .sorted((a, b) -> Double.compare(getAverage(b), getAverage(a)))
                .toList();
    }

}
