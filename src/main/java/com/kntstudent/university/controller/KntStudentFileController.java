package com.kntstudent.university.controller;

import com.kntstudent.university.dto.KntStudentDtos.FileResponse;
import com.kntstudent.university.entity.KntStudentUser;
import com.kntstudent.university.service.KntStudentFileStorageService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "Files")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/files")
public class KntStudentFileController {

    private final KntStudentFileStorageService fileStorageService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public FileResponse upload(
            @RequestPart("file") MultipartFile file,
            @AuthenticationPrincipal KntStudentUser currentUser
    ) {
        return fileStorageService.store(file, currentUser);
    }

    @GetMapping("/{id}")
    public FileResponse get(@PathVariable Long id) {
        return fileStorageService.get(id);
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<Resource> download(@PathVariable Long id) {
        KntStudentFileStorageService.DownloadResource download = fileStorageService.load(id);
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(download.contentType()))
                .header(HttpHeaders.CONTENT_DISPOSITION, ContentDisposition.attachment()
                        .filename(download.originalFileName())
                        .build()
                        .toString())
                .body(download.resource());
    }
}
