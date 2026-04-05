package com.aman.demo.Service;

import com.aman.demo.dto.PageResponse;
import com.aman.demo.dto.UserRequestDTO;
import com.aman.demo.dto.UserResponseDTO;
import com.aman.demo.entity.User;
import com.aman.demo.exception.NotFound;
import com.aman.demo.mapper.UserMapper;
import com.aman.demo.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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

    public PageResponse<UserResponseDTO> getAllUsers(String name, int page, int size, String sortBy, String direction) {

        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<User> userPage;

        if (name != null && !name.isEmpty()) {
            userPage = repo.findByNameContainingIgnoreCaseAndDeletedAtIsNull(name, pageable);
        } else {
            userPage = repo.findByDeletedAtIsNull(pageable);
        }

        List<UserResponseDTO> users = userPage.getContent()
                .stream()
                .map(mapper::toDTO)
                .toList();

        return new PageResponse<>(
                users,
                userPage.getNumber(),
                userPage.getSize(),
                userPage.getTotalPages(),
                userPage.getTotalElements()
        );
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
