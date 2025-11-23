package com.example.userservice;

import jakarta.enterprise.context.ApplicationScoped;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@ApplicationScoped
public class UserRepository {
    private final Map<UUID, User> users = new HashMap<>();

    public UserRepository() {
        users.put(UUID.randomUUID(), new User("John Doe", "john@example.com"));
        users.put(UUID.randomUUID(), new User("Jane Smith", "jane@example.com"));
        System.out.println("User IDs: " + users.keySet());
    }

    public User findById(UUID id) {
        return users.get(id);
    }

    public void save(User user) {
        users.put(user.getId(), user);
    }
}