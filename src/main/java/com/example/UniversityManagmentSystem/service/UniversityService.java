package com.example.UniversityManagmentSystem.service;


import com.example.UniversityManagmentSystem.dto.UniversityDTO;

import java.util.List;

public interface UniversityService {

    UniversityDTO create(UniversityDTO dto);

    UniversityDTO get(Long id);

    List<UniversityDTO> getAll();

    UniversityDTO update(Long id, UniversityDTO dto);

    void delete(Long id);
}
