package com.example.UniversityManagmentSystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FileDTO {

    private Long id;
    private String originalName;
    private String generatedName;
    private String path;
    private String extension;
    private Long size;
}
