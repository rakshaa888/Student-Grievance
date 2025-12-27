// package com.examly.springapp.service;

// public class UserServiceImpl {

// }
package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;

@Service
public class UserServiceImpl implements UserService {

    private final List<User> users = new ArrayList<>();
    private Long idCounter = 1L;

    @Override
    public User addUser(User user) {
        user.setUserId(idCounter++);
        if (user.getRole() == null) {
            user.setRole("CITIZEN");
        }
        users.add(user);
        return user;
    }

    @Override
    public List<User> getAllUsers() {
        return users;
    }

    @Override
    public User getUserById(Long id) {
        return users.stream()
                .filter(u -> u.getUserId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public User updateUser(Long id, User user) {
        User existing = getUserById(id);
        if (existing != null) {
            existing.setUsername(user.getUsername());
            existing.setEmail(user.getEmail());
            existing.setRole(user.getRole());
            existing.setPhoneNumber(user.getPhoneNumber());
        }
        return existing;
    }
}
