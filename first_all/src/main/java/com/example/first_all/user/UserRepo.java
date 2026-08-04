package com.example.first_all.user;

import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<user, Integer> {

Optional<user> findByName(String name);
boolean existsByName(String name);

}

