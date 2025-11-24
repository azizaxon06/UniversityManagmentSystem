package com.example.UniversityManagmentSystem.service;


import com.example.UniversityManagmentSystem.dto.GroupDTO;

import java.util.List;

public interface GroupService {

    GroupDTO create(GroupDTO dto);

    GroupDTO get(Long id);

    List<GroupDTO> getAll();

    GroupDTO update(Long id, GroupDTO dto);

    void delete(Long id);
}

