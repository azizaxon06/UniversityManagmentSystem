package com.example.UniversityManagmentSystem.mapper;

import com.example.UniversityManagmentSystem.dto.UniversityDTO;
import com.example.UniversityManagmentSystem.entity.University;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UniversityMapper {

    @Mapping(source = "image.id", target = "imageId")
    UniversityDTO toDto(University entity);

    @Mapping(target = "image", ignore = true)
    University toEntity(UniversityDTO dto);

}

