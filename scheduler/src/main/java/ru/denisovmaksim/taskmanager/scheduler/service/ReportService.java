package ru.denisovmaksim.taskmanager.scheduler.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.denisovmaksim.taskmanager.scheduler.client.TaskManagerClient;
import ru.denisovmaksim.taskmanager.scheduler.dto.UsersInternalResp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class ReportService {

    private final TaskManagerClient taskManagerClient;

    public void generateReports() {
        log.info("Generate reports");
        LocalDate date = LocalDate.now().minusDays(1);
        UsersInternalResp u = taskManagerClient.getUsersWithTasks(date, date);

    }
}
