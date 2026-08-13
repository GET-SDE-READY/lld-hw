package designpatterns.Sumit_LLD_June_2026.ticketbooking.repo;

import designpatterns.Sumit_LLD_June_2026.ticketbooking.entities.User;

public class UserRepo extends Database {

    public User findById(String userId) {
        return userList.stream().filter(user -> userId.equals(user.getId())).findAny()
                .orElseThrow(() -> new RuntimeException("User not found by id - " + userId));
    }
}
