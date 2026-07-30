package com.example.TodoList.service;

import com.example.TodoList.model.Todo;
import com.example.TodoList.repository.Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TodoService {
    @Autowired
    Repo db;

    public ResponseEntity<?> getall()
    {

        List<Todo> todos =db.findAll();

        if(todos.isEmpty())
            return ResponseEntity.status(HttpStatusCode.valueOf(404)).body("Task Not Available");
        else
            return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(todos);


    }

    public ResponseEntity<?> get_by_id(Integer id)
    {
         Optional<Todo> todo=db.findById(id);



        if(todo.isEmpty())
            return ResponseEntity.status(HttpStatusCode.valueOf(404)).build();
        else
            return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(todo.get());
    }



    public ResponseEntity<?> add_task(Todo todo)
    {

        if(db.existsById(todo.getTaskId()))
            return ResponseEntity.status(HttpStatusCode.valueOf(400)).body("Task Not Available");
        else {
            db.save(todo);
            return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(todo);
        }
    }




    public ResponseEntity<?> update_task(String name, String status)
    {

        Optional<Todo> todo=db.findByTaskName(name);
        if(todo.isEmpty())
            return ResponseEntity.status(HttpStatusCode.valueOf(400)).body("Task Not Available");
        else{
           todo.get().setStatus(status);
            return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(todo.get());}

    }






    public ResponseEntity<?> delete_task(Integer id)
    {

        Optional<Todo> todo=db.findById(id);
        if(todo.isEmpty())
            return ResponseEntity.status(HttpStatusCode.valueOf(400)).body("Task Not Available");
        else{
            db.deleteById(id);
            return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(todo.get());}
    }



}
