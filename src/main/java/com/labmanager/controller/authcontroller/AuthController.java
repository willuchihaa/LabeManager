package com.labmanager.controller.authcontroller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.labmanager.model.RegisterRequest;
import com.labmanager.model.auth.User;
import com.labmanager.model.dto.LoginRequest;
import com.labmanager.model.dto.LoginResponse;
import com.labmanager.repository.UserRepository;
import com.labmanager.services.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService auth;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    public AuthController(AuthService auth) {
        this.auth = auth;
    }

@PostMapping("/login")
public LoginResponse login(@RequestBody LoginRequest req) {
    return auth.login(req);
}

@PostMapping("/register")
public ResponseEntity<?> register(@RequestBody RegisterRequest request) {

    if (userRepository.findByEmail(request.getEmail()).isPresent()) {
        return ResponseEntity.badRequest().body("Usuário já existe!");
    }

    User user = new User();
    user.setEmail(request.getEmail());
    user.setPassword(passwordEncoder.encode(request.getPassword()));

    if (request.getRole() == null || request.getRole().isBlank()) {
        user.setRole("USER");
    } else {
        user.setRole(request.getRole());
    }

    userRepository.save(user);

    return ResponseEntity.ok("Usuário registrado com sucesso!");
}


}
