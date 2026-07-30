package com.example.TodoList.repository;

import com.example.TodoList.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface Repo extends JpaRepository<Todo, Integer> {
    Optional<Todo> findByTaskName(String TaskName);
}
