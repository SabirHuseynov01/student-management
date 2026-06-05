package com.example.studentmanagementapi.scheduler;

import com.example.studentmanagementapi.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Slf4j
@RequiredArgsConstructor
@Component
public class ReportScheduler {

    private final StudentRepository studentRepository;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");


    @Scheduled(fixedRate = 5000)
    public void generateReport() {
        log.info("Generating report... Time: {}", LocalDateTime.now().format(FORMATTER));
        long totalStudents = studentRepository.count();
        log.info("Cari telebe sayi: {}", totalStudents);
    }

    @Scheduled(fixedDelay = 10000)
    public void cleanOldReports() {
        log.info("Cleaning old reports... Time: {}", LocalDateTime.now().format(FORMATTER));
    }

    @Scheduled(cron = "0 0 9 * * MON-FRI")
    public void dailyReport() {
        log.info("Daily report started. Time: {}", LocalDateTime.now().format(FORMATTER));
        long totalStudents = studentRepository.count();
        log.info("Gunluk hesabat: Butun telebeler: {}", totalStudents);
    }
}
