package com.example.TodoList.controller;

import com.example.TodoList.model.Person;
import com.example.TodoList.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    UserService userService;
    @PostMapping("/adduser")
    public String RegisterUser(@RequestBody Person p)
    {
        return userService.addUser(p);

    }
    @PostMapping("/login")
    public String login(@RequestBody Person p)
    {
        return userService.login(p);

    }

}
