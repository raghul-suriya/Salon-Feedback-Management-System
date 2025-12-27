package com.example.springapp.service;

import java.util.List;

import com.example.springapp.model.User;

public interface UserService {

    User saveUser(User user);

    List<User> getAllUsers();

    User getUserById(Long id);

    User updateUser(Long id, User user);

    // Day 11 / 12
    List<User> getUsersByRole(String role);

    List<User> getUserByUsernameAndRole(String username, String role);
}
