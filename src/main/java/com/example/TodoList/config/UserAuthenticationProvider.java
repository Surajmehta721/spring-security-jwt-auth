package com.example.TodoList.config;

import com.example.TodoList.service.PersonDetailsService;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class UserAuthenticationProvider implements AuthenticationProvider {
    @Autowired
    PersonDetailsService personDetailsService;
    @Autowired
    PasswordEncoder passwordEncoder;
    @Override
    public @Nullable Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String pss=authentication.getCredentials().toString();
        String username=authentication.getName();
        UserDetails user=personDetailsService.loadUserByUsername(username);
        if(passwordEncoder.matches(pss ,user.getPassword()))
        {
            return new UsernamePasswordAuthenticationToken(username,pss,user.getAuthorities());
        }
        else {
            throw new BadCredentialsException("Invaild Credential");
        }

    }

    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
