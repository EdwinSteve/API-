package com.example.restapih.auth;

public record JwtResponse(String token, Long userId, String username) {}
