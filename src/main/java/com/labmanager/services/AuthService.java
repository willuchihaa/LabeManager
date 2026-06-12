package com.labmanager.services;


import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.labmanager.model.auth.User;
import com.labmanager.model.dto.LoginRequest;
import com.labmanager.model.dto.LoginResponse;
import com.labmanager.repository.UserRepository;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository repo;
    private final JwtService jwt;

    public AuthService(
            AuthenticationManager authenticationManager,
            UserRepository repo,
            JwtService jwt) 
    {
        this.authenticationManager = authenticationManager;
        this.repo = repo;
        this.jwt = jwt;
    }

    public LoginResponse login(LoginRequest req) {

        // Aqui o Spring Security valida email + senha
        Authentication auth = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(req.email(), req.password())
        );

        User user = (User) auth.getPrincipal();

        String token = jwt.generateToken(user);

        return new LoginResponse(token);
    }
}


