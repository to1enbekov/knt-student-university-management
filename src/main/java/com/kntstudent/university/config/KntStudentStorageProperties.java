package com.kntstudent.university.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.storage")
public record KntStudentStorageProperties(String uploadDir) {
}
