package designpatterns.Sumit_LLD_June_2026.ticketbooking.repo;

import designpatterns.Sumit_LLD_June_2026.ticketbooking.entities.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Database {
    public static List<City> cityList;
    public static List<User> userList;
    public static List<Booking> bookingList = new ArrayList<>();
    public static List<Movie> movieList;
    public static List<Show> showList;
    public static List<ShowSeat> showSeats = new ArrayList<>();

    {
        createUsers();
        createCities();
        createCinemas();
        createMovies();
        createShows();
        mapShowSeat();
    }

    private void mapShowSeat() {
        showList.forEach(show -> {
            show.getScreen().getSeats()
                    .forEach(seat -> {
                        showSeats.add(new ShowSeat(show, seat));
                    });
        });
    }

    private void createShows() {
        Movie batMan = movieList.stream().filter(movie -> movie.getName().equals("BatMan")).findFirst().orElse(null);
        Movie spiderMan = movieList.stream().filter(movie -> movie.getName().equals("SpiderMan")).findFirst().orElse(null);
        showList = List.of(
                new Show(cityList.getFirst().getCinemaList().getFirst().getScreens().getFirst(), batMan, getShowTime("19:00:00"), 200),
                new Show(cityList.getFirst().getCinemaList().getLast().getScreens().getFirst(), spiderMan, getShowTime("21:00:00"), 200)
        );
    }

    private LocalDateTime getShowTime(String time) {
        int[] hh_mm_ss = Arrays.stream(time.split(":")).mapToInt(Integer::parseInt).toArray();
        return LocalDateTime.of(LocalDate.now(), LocalTime.of(hh_mm_ss[0], hh_mm_ss[1], hh_mm_ss[2],0));
    }

    private void createMovies() {
        movieList = List.of(
                new Movie("SpiderMan",120),
                new Movie("BatMan",150),
                new Movie("Demon Slayer: Infinity Castle",90),
                new Movie("SuperMan",120),
                new Movie("Avengers",120),
                new Movie("Skanda",150)
        );
    }

    private void createCinemas() {
        cityList.forEach(city -> {
            city.getCinemaList().addAll(
                    List.of(
                            new Theater("PVR"),
                            new Theater("Inox"),
                            new Theater("Cinepolis"),
                            new Theater("Devgan")
                    )
            );
        });
    }

    private void createCities() {
        cityList =  List.of(
                new City("Mumbai"),
                new City("Navi-Mumbai"),
                new City("Borivali")
        );
    }

    private void createUsers() {
        userList = List.of(
                new User("sumit@gmail.com", "9898989898", "sumit"),
                new User("rohan@gmail.com", "9898989894", "rohan"),
                new User("yogi@gmail.com", "9898989899", "yogi")
        );
    }

}
