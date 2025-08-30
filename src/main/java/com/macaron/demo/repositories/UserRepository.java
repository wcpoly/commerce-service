package com.macaron.demo.repositories;
import com.macaron.demo.Models.User;


import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    // Select * From users where username = xxx
    Optional<User> findByUsername(String username);
}
