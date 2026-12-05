package ru.denisovmaksim.taskmanager.scheduler.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

@Schema(description = "Users list internal response data")
@AllArgsConstructor
@Getter
@ToString
public class UsersInternalResp {

    private final long fromId;
    private final int count;

    @Schema(description = "List of users.", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<UserInternalResp> userList;
}
