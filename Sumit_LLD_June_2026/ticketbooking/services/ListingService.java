package designpatterns.Sumit_LLD_June_2026.ticketbooking.services;

import designpatterns.Sumit_LLD_June_2026.ticketbooking.entities.*;
import designpatterns.Sumit_LLD_June_2026.ticketbooking.repo.MovieRepository;
import designpatterns.Sumit_LLD_June_2026.ticketbooking.repo.ShowSeatRepo;

import java.util.List;

public class ListingService {

    private MovieRepository movieRepo;
    private ShowSeatRepo showSeatRepo;

    public ListingService() {
        movieRepo = new MovieRepository();
    }

    public List<Movie> searchMovie(String name) {
        return movieRepo.findByName(name);
    }

    public List<ShowSeat> showSeatAvailable(String showId) {
        return showSeatRepo.showSeatAvailable(showId);
    }

}
