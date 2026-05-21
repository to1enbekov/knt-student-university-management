package com.kntstudent.university.service;

import com.kntstudent.university.entity.KntStudentUser;
import java.util.concurrent.CompletableFuture;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class KntStudentAsyncService {

    @Async("kntStudentTaskExecutor")
    public void sendWelcomeMessage(KntStudentUser user) {
        log.info("Async welcome notification prepared for {} ({})", user.getUsername(), user.getEmail());
    }

    @Async("kntStudentTaskExecutor")
    public CompletableFuture<String> recalculateCourseStats(Long courseId) {
        log.info("Async course statistics recalculation started for courseId={}", courseId);
        return CompletableFuture.completedFuture("Course statistics recalculated for courseId=" + courseId);
    }

    @Async("kntStudentTaskExecutor")
    public void processUploadedFile(Long fileId) {
        log.info("Async file processing started for fileId={}", fileId);
    }

    @Scheduled(fixedRate = 300000)
    public void logScheduledHeartbeat() {
        log.info("Scheduled health heartbeat: University Management backend is running");
    }
}
