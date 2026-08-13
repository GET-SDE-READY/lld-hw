package designpatterns.Sumit_LLD_June_2026.ticketbooking.entities;

import java.util.UUID;

public class User {
    private String id;
    private String email;
    private String phoneNo;
    private String name;

    public User(String email, String phoneNo, String name) {
        id = UUID.randomUUID().toString();
        this.email = email;
        this.phoneNo = phoneNo;
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }
}
