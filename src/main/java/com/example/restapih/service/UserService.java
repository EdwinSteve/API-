package com.example.restapih.service;

import com.example.restapih.model.User;
import com.example.restapih.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {
    private final UserRepository repo;
    private final PasswordEncoder encoder;

    public UserService(UserRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public List<User> findAll() { return repo.findAll(); }
    public User findById(Long id) { return repo.findById(id).orElseThrow(); }

    @Transactional
    public User create(String username, String email, String rawPassword) {
        if (repo.existsByUsername(username)) throw new IllegalArgumentException("username en uso");
        if (repo.existsByEmail(email)) throw new IllegalArgumentException("email en uso");
        User u = User.builder()
                .username(username)
                .email(email)
                .passwordHash(encoder.encode(rawPassword))
                .roles("USER")
                .build();
        return repo.save(u);
    }

    @Transactional
    public User update(Long id, String email) {
        var u = repo.findById(id).orElseThrow();
        u.setEmail(email);
        return repo.save(u);
    }

    public void delete(Long id) { repo.deleteById(id); }
    public User findByUsername(String username) { return repo.findByUsername(username).orElseThrow(); }
}
