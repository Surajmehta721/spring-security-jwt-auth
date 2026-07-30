package com.example.TodoList.service;

import com.example.TodoList.model.Person;
import com.example.TodoList.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public  class PersonDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo user_db;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Person user=user_db.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("User Not Found for :"+username));
        List<GrantedAuthority> authorities= List.of(new SimpleGrantedAuthority(user.getRole()));
        return new User(user.getUsername(),user.getPassword(),authorities);
    }


}
