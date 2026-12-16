package ru.denisovmaksim.taskmanager.scheduler.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

@AllArgsConstructor
@Getter
@ToString
public class UsersInternalResp {

    private final long fromId;
    private final int count;

    private List<UserInternalResp> userList;
}
