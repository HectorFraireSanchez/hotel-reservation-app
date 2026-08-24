package edu.wgu.d387_sample_code.service;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class TimezoneService {
    private static final ZoneId HOTEL_ZONE = ZoneId.of("America/Toronto");
    private static final ZoneId EASTERN_ZONE = ZoneId.of("America/New_York");
    private static final ZoneId MOUNTAIN_ZONE = ZoneId.of("America/Denver");
    private static final ZoneId UTC_ZONE = ZoneId.of("UTC");
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    public String[] getTimezones() {
        return convertPresentationTime(LocalDateTime.of(2026, 10, 16, 12, 30));
    }

    String[] convertPresentationTime(LocalDateTime hotelLocalTime) {
        ZonedDateTime hotelTime = hotelLocalTime.atZone(HOTEL_ZONE);

        return new String[]{
                formatInZone(hotelTime, EASTERN_ZONE, "ET"),
                formatInZone(hotelTime, MOUNTAIN_ZONE, "MT"),
                formatInZone(hotelTime, UTC_ZONE, "UTC")
        };
    }

    private String formatInZone(ZonedDateTime sourceTime, ZoneId targetZone, String label) {
        return sourceTime.withZoneSameInstant(targetZone).format(TIME_FORMATTER) + " " + label;
    }
}
