package ru.denisovmaksim.taskmanager.scheduler.client;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import ru.denisovmaksim.taskmanager.scheduler.dto.UsersInternalResp;

import java.time.LocalDate;
import java.util.List;

public interface TaskManagerClient {

    @GetExchange("/internal/report/users-tasks")
    UsersInternalResp getUsersWithTasks(
            @RequestParam("from") LocalDate startDateTime,
            @RequestParam("to") LocalDate endDateTime
    );
}
