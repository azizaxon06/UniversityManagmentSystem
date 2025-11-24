package com.example.UniversityManagmentSystem.service.serviceImpl;


import com.example.UniversityManagmentSystem.dto.UniversityDTO;
import com.example.UniversityManagmentSystem.entity.File;
import com.example.UniversityManagmentSystem.entity.University;
import com.example.UniversityManagmentSystem.exception.ResourceNotFoundException;
import com.example.UniversityManagmentSystem.mapper.UniversityMapper;
import com.example.UniversityManagmentSystem.repository.FileRepository;
import com.example.UniversityManagmentSystem.repository.UniversityRepository;
import com.example.UniversityManagmentSystem.service.UniversityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UniversityServiceImpl implements UniversityService {

    private final UniversityRepository universityRepository;
    private final FileRepository fileRepository;
    private final UniversityMapper mapper;

    @Override
    public UniversityDTO create(UniversityDTO dto) {

        University university = mapper.toEntity(dto);

        if (dto.getImageId() != null) {
            File file = fileRepository.findById(dto.getImageId())
                    .orElseThrow(() -> new ResourceNotFoundException("Image not found: " + dto.getImageId()));
            university.setImage(file);
        }

        University saved = universityRepository.save(university);
        return mapper.toDto(saved);
    }

    @Override
    public UniversityDTO get(Long id) {
        University university = universityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("University not found: " + id));
        return mapper.toDto(university);
    }

    @Override
    public List<UniversityDTO> getAll() {
        return universityRepository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    public UniversityDTO update(Long id, UniversityDTO dto) {

        University entity = universityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("University not found: " + id));

        entity.setName(dto.getName());
        entity.setAddress(dto.getAddress());

        if (dto.getImageId() != null) {
            File file = fileRepository.findById(dto.getImageId())
                    .orElseThrow(() -> new ResourceNotFoundException("Image not found: " + dto.getImageId()));
            entity.setImage(file);
        }

        University updated = universityRepository.save(entity);

        return mapper.toDto(updated);
    }

    @Override
    public void delete(Long id) {
        University university = universityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("University not found: " + id));

        universityRepository.delete(university);
    }
}
