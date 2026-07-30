package com.example.TodoList.controller;

import com.example.TodoList.model.Todo;
import com.example.TodoList.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class TodoController {
    @Autowired
    TodoService serve;

    @GetMapping("/gettodos")
    ResponseEntity<?> getTodos()
    {
        return serve.getall();
    }

    @GetMapping("/gettodo")
    ResponseEntity<?> getTodo(@RequestParam Integer id)
    {
        return serve.get_by_id(id);
    }

    @PostMapping("/add")
    ResponseEntity<?> addTodo(@RequestBody Todo todo)
    {
        return serve.add_task(todo);
    }

    @DeleteMapping("/remove/{id}")
    ResponseEntity<?> removeTodo(@PathVariable Integer id)
    {
        return serve.delete_task(id);
    }

    @PutMapping("/update/{name}")
    ResponseEntity<?> updateTodo(@PathVariable String name, @RequestParam String status)
    {
        return serve.update_task(name,status);
    }


}
