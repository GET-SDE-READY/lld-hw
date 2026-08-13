package designpatterns.Sumit_LLD_June_2026.ticketbooking.repo;

import designpatterns.Sumit_LLD_June_2026.ticketbooking.entities.Movie;

import java.util.List;

public class MovieRepository extends Database {

    public List<Movie> findByName(String name) {
        return movieList.stream()
                .filter(movie -> movie.getName().contains(name))
                .toList();
    }
}
