package com.example.UniversityManagmentSystem.service.serviceImpl;

import com.example.UniversityManagmentSystem.dto.FileDTO;
import com.example.UniversityManagmentSystem.entity.File;
import com.example.UniversityManagmentSystem.repository.FileRepository;
import com.example.UniversityManagmentSystem.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.UniversityManagmentSystem.exception.FileNotFoundException;
import java.nio.file.*;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FileServiceImpl implements FileService {

    private final FileRepository fileRepository;

    private final String uploadDir = "uploads/";

    @Override
    public FileDTO upload(MultipartFile file) {

        try {
            Files.createDirectories(Paths.get(uploadDir));

            String originalName = file.getOriginalFilename();
            String extension = getExtension(originalName);

            String generatedName = UUID.randomUUID() + "." + extension;
            String filePath = uploadDir + generatedName;


            Files.copy(file.getInputStream(), Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING);

            File entity = new File();
            entity.setOriginalName(originalName);
            entity.setGeneratedName(generatedName);
            entity.setExtension(extension);
            entity.setPath(filePath);
            entity.setSize(file.getSize());

            fileRepository.save(entity);

            return new FileDTO(
                    entity.getId(),
                    entity.getOriginalName(),
                    entity.getGeneratedName(),
                    entity.getPath(),
                    entity.getExtension(),
                    entity.getSize()
            );

        } catch (Exception e) {
            throw new RuntimeException("File upload error: " + e.getMessage());
        }
    }

    @Override
    public ResponseEntity<Resource> download(Long id) {

        File entity = fileRepository.findById(id)
                .orElseThrow(() -> new FileNotFoundException("File not found: " + id));

        Path path = Paths.get(entity.getPath());

        if (!Files.exists(path)) {
            throw new FileNotFoundException("File physically not found on disk");
        }

        Resource resource = new FileSystemResource(path);

        return ResponseEntity.ok()
                .contentType(getMediaType(entity.getExtension()))
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + entity.getOriginalName() + "\"")
                .body(resource);
    }

    @Override
    public void delete(Long id) {

        File entity = fileRepository.findById(id)
                .orElseThrow(() -> new FileNotFoundException("File not found: " + id));

        try {
            Files.deleteIfExists(Paths.get(entity.getPath()));
        } catch (Exception ignored) {}

        fileRepository.delete(entity);
    }

    private String getExtension(String filename) {
        if (filename == null || !filename.contains(".")) return "";
        return filename.substring(filename.lastIndexOf(".") + 1);
    }

    private MediaType getMediaType(String extension) {
        return switch (extension.toLowerCase()) {
            case "png" -> MediaType.IMAGE_PNG;
            case "jpg", "jpeg" -> MediaType.IMAGE_JPEG;
            case "pdf" -> MediaType.APPLICATION_PDF;
            default -> MediaType.APPLICATION_OCTET_STREAM;
        };
    }
}
