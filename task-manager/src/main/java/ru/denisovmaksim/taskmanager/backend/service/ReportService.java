package ru.denisovmaksim.taskmanager.backend.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.denisovmaksim.taskmanager.backend.dto.internal.UserInternalResp;
import ru.denisovmaksim.taskmanager.backend.model.User;
import ru.denisovmaksim.taskmanager.backend.repository.UserRepository;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReportService {
    private final UserRepository userRepository;
    private final FixedTimeZoneProvider fixedTimeZoneProvider;

    public List<UserInternalResp> findUsersWithIncompleteTasksOrCompletedBetween(
            LocalDate from, LocalDate to,
            Long fromId, Integer count) {

        ZoneId zoneId = fixedTimeZoneProvider.getZone();
        ZoneOffset offset = zoneId.getRules().getOffset(Instant.now());

        Instant start = from.atStartOfDay(offset).toInstant();
        Instant end = to.atTime(LocalTime.MAX).toInstant(offset);

        return userRepository.findUsersWithIncompleteTasksOrCompletedBetween(fromId, count, start, end)
                .stream()
                .map(user -> new UserInternalResp(user.getId(), user.getEmail()))
                .toList();
    }

    public User getUserWithIncompleteTasksOrCompletedBetween(
            Long userId,
            LocalDateTime startDateTime,
            LocalDateTime endDateTime) {
        startDateTime = (startDateTime == null) ? LocalDateTime.MIN : startDateTime;
        endDateTime = (endDateTime == null) ? LocalDateTime.MAX : endDateTime;
        ZoneId zoneId = fixedTimeZoneProvider.getZone();
        Instant start = startDateTime.atZone(zoneId).toInstant();
        Instant end = endDateTime.atZone(zoneId).toInstant();
        return userRepository.getUserWithIncompleteTasksOrCompletedBetween(userId, start, end);
    }
}
