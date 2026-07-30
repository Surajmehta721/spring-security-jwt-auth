package com.example.TodoList.repository;

import com.example.TodoList.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<Person,Long> {
    Optional<Person> findByUsername(String username);

}
