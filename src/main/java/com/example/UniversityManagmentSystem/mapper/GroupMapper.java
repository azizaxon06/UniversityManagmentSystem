package com.example.UniversityManagmentSystem.mapper;

import com.example.UniversityManagmentSystem.dto.GroupDTO;
import com.example.UniversityManagmentSystem.entity.GroupEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface GroupMapper {

    @Mapping(source = "faculty.id", target = "facultyId")
    GroupDTO toDto(GroupEntity entity);

    @Mapping(target = "faculty", ignore = true)
    GroupEntity toEntity(GroupDTO dto);

}
