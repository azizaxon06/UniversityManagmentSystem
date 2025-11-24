package com.example.UniversityManagmentSystem.service;

import com.example.UniversityManagmentSystem.dto.FileDTO;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

public interface FileService {

    FileDTO upload(MultipartFile file);

    ResponseEntity<Resource> download(Long id);

    void delete(Long id);
}

