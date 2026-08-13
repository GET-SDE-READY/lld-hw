package designpatterns.Sumit_LLD_June_2026.ticketbooking.services;

import designpatterns.Sumit_LLD_June_2026.ticketbooking.entities.User;

import java.util.List;

public class UserService {

    private List<User> users;

    public UserService() {
        createDummyUsers();
    }

    private void createDummyUsers() {
        users = List.of(
                new User("sumit@gmail.com", "98208 35148", "SumitP"),
                new User("rohan@gmail.com", "98208 35149", "RohanP"),
                new User("yogesh@gmail.com", "98208 35150", "YogeshC")
        );
    }

    public User getByName(String name) {
        return users.stream()
                .filter(user -> user.getName().equals(name))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("User not found by name: " + name));
    }
}
