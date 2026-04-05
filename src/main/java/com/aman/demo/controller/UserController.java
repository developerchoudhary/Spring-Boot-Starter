package com.aman.demo.controller;

import com.aman.demo.Service.UserService;
import com.aman.demo.dto.ApiResponse;
import com.aman.demo.dto.PageResponse;
import com.aman.demo.dto.UserRequestDTO;
import com.aman.demo.dto.UserResponseDTO;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponseDTO>> getUser(@PathVariable Long id) {

        UserResponseDTO user = service.getUser(id);

        ApiResponse<UserResponseDTO> response = new ApiResponse<>(
                true,
                "User fetched successfully",
                user
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<UserResponseDTO>>> getUsers(
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {

        PageResponse<UserResponseDTO> users = service.getAllUsers(name, page, size, sortBy, direction);

        ApiResponse<PageResponse<UserResponseDTO>> response = new ApiResponse<>(
                true,
                "Users fetched successfully",
                users
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponseDTO>> createUser(@Valid @RequestBody UserRequestDTO dto) {

        UserResponseDTO user = service.createUser(dto);

        ApiResponse<UserResponseDTO> response = new ApiResponse<>(
                true,
                "User created successfully",
                user
        );

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponseDTO>> updateUser(@PathVariable Long id, @RequestBody UserRequestDTO dto) {

        UserResponseDTO updatedUser = service.updateUser(id, dto);

        ApiResponse<UserResponseDTO> response = new ApiResponse<>(
                true,
                "User updated successfully",
                updatedUser
        );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponseDTO>> deleteUser(@PathVariable Long id) {

        UserResponseDTO deletedUser = service.deleteUser(id);

        ApiResponse<UserResponseDTO> response = new ApiResponse<>(
                true,
                "User deleted successfully",
                deletedUser
        );

        return ResponseEntity.ok(response);
    }
}
