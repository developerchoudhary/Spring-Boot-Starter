package com.aman.demo.Service;

import com.aman.demo.dto.UserRequestDTO;
import com.aman.demo.dto.UserResponseDTO;
import com.aman.demo.entity.User;
import com.aman.demo.mapper.UserMapper;
import com.aman.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repo;
    private final UserMapper mapper;

    public UserService(UserRepository repo, UserMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    public List<UserResponseDTO> getAllUsers() {
        List<User> users = repo.findAll();
        return mapper.toDTOList(users);
    }

    public UserResponseDTO saveUser(UserRequestDTO dto) {
        User user = mapper.toEntity(dto);
        User saved = repo.save(user);
        return mapper.toDTO(saved);
    }
}
