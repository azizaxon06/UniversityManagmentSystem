package com.example.UniversityManagmentSystem.mapper;

import com.example.UniversityManagmentSystem.dto.FileDTO;
import com.example.UniversityManagmentSystem.entity.File;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface FileMapper {

    @Mapping(target = "path", source = "path")
    FileDTO toDto(File entity);

    File toEntity(FileDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(@MappingTarget File entity, FileDTO dto);
}

