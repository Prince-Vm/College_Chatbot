package com.abccollege.chatbot.dto;
import jakarta.validation.constraints.*;
public record AuthRequest(@NotBlank String name, @Email @NotBlank String email, @Size(min=8,message="Password must be at least 8 characters") String password) {}
