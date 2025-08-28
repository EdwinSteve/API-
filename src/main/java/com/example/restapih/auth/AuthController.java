package com.example.restapih.auth;

import com.example.restapih.model.User;
import com.example.restapih.repository.UserRepository;
import com.example.restapih.security.JwtService;
import com.example.restapih.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService users;
    private final UserRepository userRepo;
    private final AuthenticationManager authManager;
    private final PasswordEncoder encoder;
    private final JwtService jwt;

    public AuthController(UserService users, UserRepository userRepo, AuthenticationManager authManager, PasswordEncoder encoder, JwtService jwt) {
        this.users = users; this.userRepo = userRepo; this.authManager = authManager; this.encoder = encoder; this.jwt = jwt;
    }

    @PostMapping("/register")
    public ResponseEntity<JwtResponse> register(@Valid @RequestBody RegisterRequest req){
        User u = users.create(req.username(), req.email(), req.password());
        String token = jwt.generate(u.getUsername());
        return ResponseEntity.ok(new JwtResponse(token, u.getId(), u.getUsername()));
    }

    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@Valid @RequestBody LoginRequest req){
        Authentication auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(req.username(), req.password()));
        String token = jwt.generate(auth.getName());
        User u = userRepo.findByUsername(auth.getName()).orElseThrow();
        return ResponseEntity.ok(new JwtResponse(token, u.getId(), u.getUsername()));
    }
}
