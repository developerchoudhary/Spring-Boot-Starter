package com.aman.demo.Service;

import com.aman.demo.dto.UserRequestDTO;
import com.aman.demo.dto.UserResponseDTO;
import com.aman.demo.entity.User;
import com.aman.demo.exception.NotFound;
import com.aman.demo.mapper.UserMapper;
import com.aman.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserService {

    private final UserRepository repo;
    private final UserMapper mapper;

    public UserService(UserRepository repo, UserMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    public UserResponseDTO getUser(Long id) {
        User user = repo.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new NotFound("User not found"));

        return mapper.toDTO(user);
    }

    public List<UserResponseDTO> getAllUsers() {
        List<User> users = repo.findByDeletedAtIsNull();
        return mapper.toDTOList(users);
    }

    public UserResponseDTO createUser(UserRequestDTO dto) {
        User user = mapper.toEntity(dto);
        User saved = repo.save(user);
        return mapper.toDTO(saved);
    }

    public UserResponseDTO updateUser(Long id, UserRequestDTO dto) {
        User user = repo.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new NotFound("User not found"));

        mapper.updateEntityFromDTO(dto, user);

        User updated = repo.save(user);

        return mapper.toDTO(updated);
    }

    public UserResponseDTO deleteUser(Long id) {

        User user = repo.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new NotFound("User not found"));

        user.setDeletedAt(LocalDateTime.now());

        User deleted = repo.save(user);

        return mapper.toDTO(deleted);
    }
}
