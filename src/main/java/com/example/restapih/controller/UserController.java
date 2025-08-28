package com.example.restapih.controller;

import com.example.restapih.model.User;
import com.example.restapih.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService service;
    public UserController(UserService service){ this.service = service; }

    @GetMapping public List<User> all(){ return service.findAll(); }
    @GetMapping("/{id}") public User one(@PathVariable Long id){ return service.findById(id); }
    @PutMapping("/{id}") public User update(@PathVariable Long id, @RequestParam String email){ return service.update(id, email); }
    @DeleteMapping("/{id}") public ResponseEntity<?> delete(@PathVariable Long id){ service.delete(id); return ResponseEntity.noContent().build(); }

    @GetMapping("/me") public User me(@AuthenticationPrincipal UserDetails me){ return service.findByUsername(me.getUsername()); }
}
