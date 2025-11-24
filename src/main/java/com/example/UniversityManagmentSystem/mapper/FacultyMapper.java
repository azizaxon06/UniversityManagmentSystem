package com.example.UniversityManagmentSystem.mapper;

import com.example.UniversityManagmentSystem.dto.FacultyDTO;
import com.example.UniversityManagmentSystem.entity.Faculty;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface FacultyMapper {

    @Mapping(source = "university.id", target = "universityId")
    FacultyDTO toDto(Faculty entity);

    @Mapping(target = "university", ignore = true)
    Faculty toEntity(FacultyDTO dto);

//    @Mapping(target = "university", ignore = true)
//    void updateEntity(@MappingTarget Faculty entity, FacultyDTO dto);
}

