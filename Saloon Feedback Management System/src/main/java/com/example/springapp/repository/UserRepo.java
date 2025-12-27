package com.example.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.springapp.model.User;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {

    List<User> findByRole(String role);

    List<User> findByUsernameAndRole(String username, String role);
}
