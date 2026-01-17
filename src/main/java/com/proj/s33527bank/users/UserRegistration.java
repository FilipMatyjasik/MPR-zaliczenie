package com.proj.s33527bank.users;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class UserRegistration {
    private final Map<Long, User> userMap = new HashMap<>(); // HashMapa pod przechowywanie klientów po id

    public void addUser (User user) {
        userMap.put(user.getId(), user);
    }

    public User getUserById(Long id) {
        return userMap.get(id);
    }
}

