package com.aman.demo.mapper;

import com.aman.demo.dto.UserRequestDTO;
import com.aman.demo.dto.UserResponseDTO;
import com.aman.demo.entity.User;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toEntity(UserRequestDTO dto);

    UserResponseDTO toDTO(User user);

    List<UserResponseDTO> toDTOList(List<User> users);
}
