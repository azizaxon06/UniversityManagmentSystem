package com.example.UniversityManagmentSystem.service.serviceImpl;


import com.example.UniversityManagmentSystem.dto.UserDTO;
import com.example.UniversityManagmentSystem.entity.GroupEntity;
import com.example.UniversityManagmentSystem.entity.User;
import com.example.UniversityManagmentSystem.exception.ResourceNotFoundException;
import com.example.UniversityManagmentSystem.mapper.UserMapper;
import com.example.UniversityManagmentSystem.repository.GroupRepository;
import com.example.UniversityManagmentSystem.repository.UserRepository;
import com.example.UniversityManagmentSystem.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final GroupRepository groupRepository;
    private final UserMapper mapper;

    @Override
    public UserDTO create(UserDTO dto) {

        User user = mapper.toEntity(dto);

        if (dto.getGroupId() != null) {
            GroupEntity group = groupRepository.findById(dto.getGroupId())
                    .orElseThrow(() -> new ResourceNotFoundException("Group not found: " + dto.getGroupId()));
            user.setGroup(group);
        }


        user.setPassword(dto.getPassword());
        user.setRole(dto.getRole());

        userRepository.save(user);

        return mapper.toDto(user);
    }

    @Override
    public UserDTO get(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));

        return mapper.toDto(user);
    }

    @Override
    public List<UserDTO> getAll() {
        return userRepository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public UserDTO update(Long id, UserDTO dto) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));

        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setMiddleName(dto.getMiddleName());
        user.setPhone(dto.getPhone());
        user.setEmail(dto.getEmail());
        user.setAddress(dto.getAddress());
        user.setUsername(dto.getUsername());
        user.setRole(dto.getRole());

        if (dto.getGroupId() != null) {
            GroupEntity group = groupRepository.findById(dto.getGroupId())
                    .orElseThrow(() -> new ResourceNotFoundException("Group not found: " + dto.getGroupId()));
            user.setGroup(group);
        }

        if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
            user.setPassword(dto.getPassword());
        }

        userRepository.save(user);

        return mapper.toDto(user);
    }

    @Override
    public void delete(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));

        userRepository.delete(user);
    }
}

