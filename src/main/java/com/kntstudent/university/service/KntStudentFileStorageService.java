package com.kntstudent.university.service;

import com.kntstudent.university.config.KntStudentStorageProperties;
import com.kntstudent.university.dto.KntStudentDtos.FileResponse;
import com.kntstudent.university.entity.KntStudentStoredFile;
import com.kntstudent.university.entity.KntStudentUser;
import com.kntstudent.university.exception.KntStudentBadRequestException;
import com.kntstudent.university.exception.KntStudentResourceNotFoundException;
import com.kntstudent.university.mapper.KntStudentUniversityMapper;
import com.kntstudent.university.repository.KntStudentStoredFileRepository;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class KntStudentFileStorageService {

    private final KntStudentStorageProperties storageProperties;
    private final KntStudentStoredFileRepository storedFileRepository;
    private final KntStudentUniversityMapper mapper;
    private final KntStudentAsyncService asyncService;

    @Transactional
    public FileResponse store(MultipartFile file, KntStudentUser uploadedBy) {
        if (file.isEmpty()) {
            throw new KntStudentBadRequestException("File is empty");
        }

        String originalName = StringUtils.cleanPath(file.getOriginalFilename() == null
                ? "uploaded-file"
                : file.getOriginalFilename());
        String extension = "";
        int extensionIndex = originalName.lastIndexOf('.');
        if (extensionIndex >= 0) {
            extension = originalName.substring(extensionIndex);
        }
        String storedName = UUID.randomUUID() + extension;

        Path root = uploadRoot();
        Path target = root.resolve(storedName).normalize();
        try {
            Files.createDirectories(root);
            try (InputStream inputStream = file.getInputStream()) {
                Files.copy(inputStream, target, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException ex) {
            throw new KntStudentBadRequestException("Could not store file: " + ex.getMessage());
        }

        KntStudentStoredFile storedFile = KntStudentStoredFile.builder()
                .originalFileName(originalName)
                .storedFileName(storedName)
                .contentType(file.getContentType() == null ? "application/octet-stream" : file.getContentType())
                .size(file.getSize())
                .storagePath(target.toString())
                .uploadedAt(LocalDateTime.now())
                .uploadedBy(uploadedBy)
                .build();
        KntStudentStoredFile saved = storedFileRepository.save(storedFile);
        asyncService.processUploadedFile(saved.getId());
        return mapper.toFileResponse(saved);
    }

    @Transactional(readOnly = true)
    public FileResponse get(Long id) {
        return mapper.toFileResponse(findEntity(id));
    }

    @Transactional(readOnly = true)
    public DownloadResource load(Long id) {
        KntStudentStoredFile storedFile = findEntity(id);
        Resource resource = new FileSystemResource(storedFile.getStoragePath());
        if (!resource.exists() || !resource.isReadable()) {
            throw new KntStudentResourceNotFoundException("Physical file is missing: " + storedFile.getOriginalFileName());
        }
        return new DownloadResource(resource, storedFile.getContentType(), storedFile.getOriginalFileName());
    }

    public KntStudentStoredFile findEntity(Long id) {
        return storedFileRepository.findById(id)
                .orElseThrow(() -> new KntStudentResourceNotFoundException("File not found: " + id));
    }

    private Path uploadRoot() {
        return Paths.get(storageProperties.uploadDir()).toAbsolutePath().normalize();
    }

    public record DownloadResource(Resource resource, String contentType, String originalFileName) {
    }
}
