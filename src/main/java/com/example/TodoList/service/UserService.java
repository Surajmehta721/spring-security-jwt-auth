package com.example.TodoList.service;

import com.example.TodoList.model.Person;
import com.example.TodoList.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepo user_db;
    @Autowired
    PasswordEncoder codedpass;
    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    JwtService jwtService;

    public String addUser(Person p) {
        Optional<Person> user=user_db.findByUsername(p.getUsername());
        if(user.isPresent())
            return "User Already Exist for :"+p.getUsername();
        else {
            String hspw=codedpass.encode(p.getPassword());
            p.setId(null);
            p.setPassword(hspw);
            user_db.save(p);
        }
        return p.getUsername()+"got registered Successfully";
    }

    public String login(Person p) throws AuthenticationException {
        Authentication Auth=authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(p.getUsername(),p.getPassword()));
        if(Auth.isAuthenticated())
            return jwtService.generateToken(p.getUsername());
        return "Login Failed";
    }
}
