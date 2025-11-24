package com.example.UniversityManagmentSystem.controller;


import com.example.UniversityManagmentSystem.dto.GroupDTO;
import com.example.UniversityManagmentSystem.service.GroupService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/groups")
@RequiredArgsConstructor
@Tag(name = "Group", description = "Group CRUD APIs")
public class GroupController {

    private final GroupService groupService;

    @PostMapping
    public GroupDTO create(@RequestBody GroupDTO dto) {
        return groupService.create(dto);
    }

    @GetMapping("/{id}")
    public GroupDTO getById(@PathVariable Long id) {
        return groupService.get(id);
    }

    @GetMapping
    public List<GroupDTO> getAll() {
        return groupService.getAll();
    }

    @PutMapping("/{id}")
    public GroupDTO update(@PathVariable Long id, @RequestBody GroupDTO dto) {
        return groupService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        groupService.delete(id);
        return "Group deleted successfully";
    }
}

