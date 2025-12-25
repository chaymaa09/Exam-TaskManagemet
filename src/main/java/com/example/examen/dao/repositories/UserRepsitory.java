package com.example.examen.dao.repositories;

import com.example.examen.dao.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepsitory extends JpaRepository<User, Long> {
     User findByUsername(String username);
}
