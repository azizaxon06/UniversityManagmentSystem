package com.example.UniversityManagmentSystem.controller;

import com.example.UniversityManagmentSystem.dto.FileDTO;
import com.example.UniversityManagmentSystem.service.FileService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/files")
@RequiredArgsConstructor
@Tag(name = "File", description = "File upload & download APIs")
public class FileController {

    private final FileService fileService;

    @PostMapping("/upload")
    public FileDTO upload(@RequestParam("file") MultipartFile file) {
        return fileService.upload(file);
    }

    @GetMapping("/download/{id}")
    public ResponseEntity<Resource> download(@PathVariable Long id) {
        return fileService.download(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        fileService.delete(id);
        return "File deleted successfully";
    }
}
