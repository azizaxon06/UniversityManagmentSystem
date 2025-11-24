package com.example.UniversityManagmentSystem.mapper;

import com.example.UniversityManagmentSystem.dto.UserDTO;
import com.example.UniversityManagmentSystem.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(source = "group.id", target = "groupId")
    @Mapping(source = "role", target = "role")
    UserDTO toDto(User entity);

    @Mapping(target = "group", ignore = true)
    @Mapping(target = "password", ignore = true)
    User toEntity(UserDTO dto);

}

