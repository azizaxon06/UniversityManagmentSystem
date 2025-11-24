package com.example.UniversityManagmentSystem.service.serviceImpl;


import com.example.UniversityManagmentSystem.dto.FacultyDTO;
import com.example.UniversityManagmentSystem.entity.Faculty;
import com.example.UniversityManagmentSystem.entity.University;
import com.example.UniversityManagmentSystem.exception.ResourceNotFoundException;
import com.example.UniversityManagmentSystem.mapper.FacultyMapper;
import com.example.UniversityManagmentSystem.repository.FacultyRepository;
import com.example.UniversityManagmentSystem.repository.UniversityRepository;
import com.example.UniversityManagmentSystem.service.FacultyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FacultyServiceImpl implements FacultyService {

    private final FacultyRepository facultyRepository;
    private final UniversityRepository universityRepository;
    private final FacultyMapper mapper;

    @Override
    public FacultyDTO create(FacultyDTO dto) {


        Faculty faculty = mapper.toEntity(dto);


        University university = universityRepository.findById(dto.getUniversityId())
                .orElseThrow(() -> new ResourceNotFoundException("University not found: " + dto.getUniversityId()));

        faculty.setUniversity(university);
        faculty.setCreatedDate(LocalDateTime.now());
        faculty.setDeleted(false);

        facultyRepository.save(faculty);

        return mapper.toDto(faculty);
    }

    @Override
    public FacultyDTO get(Long id) {

        Faculty faculty = facultyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found: " + id));

        return mapper.toDto(faculty);
    }

    @Override
    public List<FacultyDTO> getAll() {
        return facultyRepository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    public FacultyDTO update(Long id, FacultyDTO dto) {

        Faculty faculty = facultyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found: " + id));

        faculty.setName(dto.getName());
        faculty.setModifiedDate(LocalDateTime.now());


        if (dto.getUniversityId() != null) {
            University university = universityRepository.findById(dto.getUniversityId())
                    .orElseThrow(() -> new ResourceNotFoundException("University not found: " + dto.getUniversityId()));
            faculty.setUniversity(university);
        }

        facultyRepository.save(faculty);

        return mapper.toDto(faculty);
    }

    @Override
    public void delete(Long id) {

        Faculty faculty = facultyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found: " + id));

        faculty.setDeleted(true);
        faculty.setModifiedDate(LocalDateTime.now());

        facultyRepository.save(faculty);
    }
}

