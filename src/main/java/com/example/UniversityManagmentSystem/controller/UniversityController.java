package com.example.UniversityManagmentSystem.controller;


import com.example.UniversityManagmentSystem.dto.UniversityDTO;
import com.example.UniversityManagmentSystem.service.UniversityService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/universities")
@RequiredArgsConstructor
@Tag(name = "University", description = "University CRUD APIs")
public class UniversityController {

    private final UniversityService universityService;

    @PostMapping
    public UniversityDTO create(@RequestBody UniversityDTO dto) {
        return universityService.create(dto);
    }

    @GetMapping("/{id}")
    public UniversityDTO getById(@PathVariable Long id) {
        return universityService.get(id);
    }

    @GetMapping
    public List<UniversityDTO> getAll() {
        return universityService.getAll();
    }

    @PutMapping("/{id}")
    public UniversityDTO update(@PathVariable Long id, @RequestBody UniversityDTO dto) {
        return universityService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        universityService.delete(id);
        return "University deleted successfully";
    }
}

