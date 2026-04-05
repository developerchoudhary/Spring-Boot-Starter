package com.aman.demo.dto;

import java.time.LocalDateTime;

public record UserResponseDTO(Long id, String name, LocalDateTime createdAt, LocalDateTime updatedAt) {}
