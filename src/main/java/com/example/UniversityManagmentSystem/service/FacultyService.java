package com.example.UniversityManagmentSystem.service;

import com.example.UniversityManagmentSystem.dto.FacultyDTO;

import java.util.List;

public interface FacultyService {

    FacultyDTO create(FacultyDTO dto);

    FacultyDTO get(Long id);

    List<FacultyDTO> getAll();

    FacultyDTO update(Long id, FacultyDTO dto);

    void delete(Long id);
}
