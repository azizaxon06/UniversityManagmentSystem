package com.example.UniversityManagmentSystem.service.serviceImpl;

import com.example.UniversityManagmentSystem.dto.GroupDTO;
import com.example.UniversityManagmentSystem.entity.Faculty;
import com.example.UniversityManagmentSystem.entity.GroupEntity;
import com.example.UniversityManagmentSystem.exception.ResourceNotFoundException;
import com.example.UniversityManagmentSystem.mapper.GroupMapper;
import com.example.UniversityManagmentSystem.repository.FacultyRepository;
import com.example.UniversityManagmentSystem.repository.GroupRepository;
import com.example.UniversityManagmentSystem.service.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GroupServiceImpl implements GroupService {

    private final GroupRepository groupRepository;
    private final FacultyRepository facultyRepository;
    private final GroupMapper mapper;

    @Override
    public GroupDTO create(GroupDTO dto) {

        GroupEntity group = mapper.toEntity(dto);

        Faculty faculty = facultyRepository.findById(dto.getFacultyId())
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found: " + dto.getFacultyId()));

        group.setFaculty(faculty);

        groupRepository.save(group);

        return mapper.toDto(group);
    }

    @Override
    public GroupDTO get(Long id) {

        GroupEntity group = groupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Group not found: " + id));

        return mapper.toDto(group);
    }

    @Override
    public List<GroupDTO> getAll() {
        return groupRepository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public GroupDTO update(Long id, GroupDTO dto) {

        GroupEntity group = groupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Group not found: " + id));

        group.setName(dto.getName());

        if (dto.getFacultyId() != null) {
            Faculty faculty = facultyRepository.findById(dto.getFacultyId())
                    .orElseThrow(() -> new ResourceNotFoundException("Faculty not found: " + dto.getFacultyId()));
            group.setFaculty(faculty);
        }

        groupRepository.save(group);

        return mapper.toDto(group);
    }

    @Override
    public void delete(Long id) {

        GroupEntity group = groupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Group not found: " + id));

        groupRepository.delete(group);
    }
}

