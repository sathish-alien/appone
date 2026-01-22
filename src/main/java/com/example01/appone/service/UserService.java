package com.example01.appone.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example01.appone.model.User;

@Service
public class UserService {
    private List<User> users = new ArrayList<>();
    public UserService() {
        users.add(new User(1, "Sathish", "sathish@mail.com"));
        users.add(new User(2, "Kumar", "kumar@mail.com"));
    }
    public List<User> getAllUsers() {
        return users;
    }
    public User addUser(User user) {
        users.add(user);
        return user;
    }
    public User updateUser(int id, User updatedUser) {
        for (User user : users) {
            if (user.getId() == id) {
                user.setName(updatedUser.getName());
                user.setEmail(updatedUser.getEmail());
                return user;
            }
        }
        return null;
    }
    public boolean deleteUser(int id) {
        return users.removeIf(user -> user.getId() == id);
    }
}
