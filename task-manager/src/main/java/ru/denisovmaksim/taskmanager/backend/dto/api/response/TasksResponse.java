package ru.denisovmaksim.taskmanager.backend.dto.api.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Schema(description = "Tasks list response data")
@AllArgsConstructor
@Getter
public class TasksResponse {
    @Schema(description = "List of tasks.", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<TaskResponse> taskList;
 }
