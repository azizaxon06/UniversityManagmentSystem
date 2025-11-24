package com.example.UniversityManagmentSystem.controller;

import com.example.UniversityManagmentSystem.dto.FacultyDTO;
import com.example.UniversityManagmentSystem.service.FacultyService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/faculties")
@RequiredArgsConstructor
@Tag(name = "Faculty", description = "Faculty CRUD APIs")
public class FacultyController {

    private final FacultyService facultyService;

    @PostMapping
    public FacultyDTO create(@RequestBody FacultyDTO dto) {
        return facultyService.create(dto);
    }

    @GetMapping("/{id}")
    public FacultyDTO getById(@PathVariable Long id) {
        return facultyService.get(id);
    }

    @GetMapping
    public List<FacultyDTO> getAll() {
        return facultyService.getAll();
    }

    @PutMapping("/{id}")
    public FacultyDTO update(@PathVariable Long id, @RequestBody FacultyDTO dto) {
        return facultyService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        facultyService.delete(id);
        return "Faculty deleted successfully (soft delete)";
    }
}

