package com.example.restapih.auth;

import jakarta.validation.constraints.*;

public record RegisterRequest(@NotBlank @Size(min=3,max=40) String username,
                              @Email @NotBlank String email,
                              @NotBlank @Size(min=6,max=100) String password) {}
