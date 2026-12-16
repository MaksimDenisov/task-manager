package ru.denisovmaksim.taskmanager.backend.service;

import org.springframework.stereotype.Component;

import java.time.ZoneId;

@Component
public class FixedTimeZoneProvider {
    private static final String IANA_ZONE = "Europe/Moscow";
    private static final ZoneId ZONE_ID = ZoneId.of(IANA_ZONE);

    public ZoneId getZone() {
        return ZONE_ID;
    }
}
